package bank

import (
	"fmt"
	"time"
)

// Account balances are in paise (₹1 = 100 paise).
type Account struct {
	ID      string
	Owner   string
	Balance int64
}

type Transaction struct {
	FromID string
	ToID   string
	Amount int64
	Fee    int64
	At     time.Time
}

// Store keeps accounts, transactions and processed transfer keys in memory.
type Store struct {
	accounts     map[string]*Account
	processed    []string
	Transactions []Transaction
}

func NewStore() *Store {
	return &Store{accounts: map[string]*Account{}}
}

func (s *Store) Add(a *Account) *Account {
	s.accounts[a.ID] = a
	return a
}

func (s *Store) Get(id string) (*Account, error) {
	a, ok := s.accounts[id]
	if !ok {
		return nil, fmt.Errorf("%w: %s", ErrAccountNotFound, id)
	}
	return a, nil
}

// IsProcessed reports whether a transfer with this idempotency key already went through.
func (s *Store) IsProcessed(key string) bool {
	for _, k := range s.processed {
		if k == key {
			return true
		}
	}
	return false
}

// MarkProcessed records the idempotency key of a transfer that went through.
func (s Store) MarkProcessed(key string) {
	s.processed = append(s.processed, key)
}
