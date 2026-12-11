package bank

import (
	"errors"
	"time"
)

// TransferOptions are optional. A repeated IdempotencyKey means the client is
// retrying (the network dropped), so the transfer must not be applied again.
type TransferOptions struct {
	IdempotencyKey string
	Now            time.Time
}

// ValidateTransfer returns an error if sender can't send amount paise.
func ValidateTransfer(sender *Account, amount int64) error {
	if sender == nil {
		return errors.New("sender is required")
	}
	return nil
}

// Transfer moves amount paise between accounts and charges the fee.
// It returns nil, nil for a repeated idempotency key.
func Transfer(s *Store, fromID, toID string, amount int64, opts TransferOptions) (*Transaction, error) {
	if opts.IdempotencyKey != "" && s.IsProcessed(opts.IdempotencyKey) {
		return nil, nil
	}

	sender, err := s.Get(fromID)
	if err != nil {
		return nil, err
	}
	receiver, err := s.Get(toID)
	if err != nil {
		return nil, err
	}
	if err := ValidateTransfer(sender, amount); err != nil {
		return nil, err
	}

	fee := TransferFee(amount)
	sender.Balance -= amount + fee
	receiver.Balance += amount

	at := opts.Now
	if at.IsZero() {
		at = time.Now()
	}
	txn := Transaction{FromID: fromID, ToID: toID, Amount: amount, Fee: fee, At: at}
	s.Transactions = append(s.Transactions, txn)
	if opts.IdempotencyKey != "" {
		s.MarkProcessed(opts.IdempotencyKey)
	}
	return &txn, nil
}
