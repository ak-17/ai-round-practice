package bank

// Task 1: transfers.

import (
	"errors"
	"testing"
)

func TestTransferMovesMoneyAndChargesFee(t *testing.T) {
	s := makeStore(map[string]int64{"asha": 10_000, "ravi": 0})
	if _, err := Transfer(s, "asha", "ravi", 5_000, TransferOptions{}); err != nil {
		t.Fatal(err)
	}
	wantEqual(t, "ravi", 5_000, balance(t, s, "ravi"))
	wantEqual(t, "asha", 10_000-5_000-75, balance(t, s, "asha"))
}

func TestTransferInsufficientFunds(t *testing.T) {
	s := makeStore(map[string]int64{"asha": 1_000, "ravi": 0})
	_, err := Transfer(s, "asha", "ravi", 5_000, TransferOptions{})
	if !errors.Is(err, ErrInsufficientFunds) {
		t.Errorf("want ErrInsufficientFunds, got %v", err)
	}
	wantEqual(t, "asha", 1_000, balance(t, s, "asha"))
	wantEqual(t, "ravi", 0, balance(t, s, "ravi"))
}

func TestRejectsZeroAndNegativeAmounts(t *testing.T) {
	for _, amount := range []int64{0, -50_000} {
		s := makeStore(map[string]int64{"asha": 10_000, "ravi": 10_000})
		_, err := Transfer(s, "asha", "ravi", amount, TransferOptions{})
		if !errors.Is(err, ErrInvalidAmount) {
			t.Errorf("amount %d: want ErrInvalidAmount, got %v", amount, err)
		}
		wantEqual(t, "asha", 10_000, balance(t, s, "asha"))
		wantEqual(t, "ravi", 10_000, balance(t, s, "ravi"))
	}
}

func TestUnknownAccount(t *testing.T) {
	s := makeStore(map[string]int64{"asha": 10_000})
	_, err := Transfer(s, "asha", "nobody", 1_000, TransferOptions{})
	if !errors.Is(err, ErrAccountNotFound) {
		t.Errorf("want ErrAccountNotFound, got %v", err)
	}
}
