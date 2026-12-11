package bank

// Task 4 (feature): daily limit. Set task4Enabled to true when you start.

import (
	"errors"
	"testing"
	"time"
)

const task4Enabled = false

var day = time.Date(2027, 1, 15, 10, 0, 0, 0, time.UTC)

func startTask4(t *testing.T) {
	if !task4Enabled {
		t.Skip("Task 4: set task4Enabled to true when you start the feature")
	}
}

func TestCanSendUpToTheLimit(t *testing.T) {
	startTask4(t)
	s := makeStore(map[string]int64{"asha": 10_000_000, "ravi": 0})
	Transfer(s, "asha", "ravi", 3_000_000, TransferOptions{Now: day})
	Transfer(s, "asha", "ravi", 2_000_000, TransferOptions{Now: day.Add(2 * time.Hour)})
	wantEqual(t, "ravi", 5_000_000, balance(t, s, "ravi"))
}

func TestBlocksTransferOverTheLimit(t *testing.T) {
	startTask4(t)
	s := makeStore(map[string]int64{"asha": 10_000_000, "ravi": 0})
	Transfer(s, "asha", "ravi", 4_000_000, TransferOptions{Now: day})
	_, err := Transfer(s, "asha", "ravi", 1_500_000, TransferOptions{Now: day.Add(time.Hour)})
	if !errors.Is(err, ErrDailyLimitExceeded) {
		t.Errorf("want ErrDailyLimitExceeded, got %v", err)
	}
	wantEqual(t, "ravi", 4_000_000, balance(t, s, "ravi"))
}

func TestLimitResetsNextDay(t *testing.T) {
	startTask4(t)
	s := makeStore(map[string]int64{"asha": 10_000_000, "ravi": 0})
	Transfer(s, "asha", "ravi", 5_000_000, TransferOptions{Now: day})
	Transfer(s, "asha", "ravi", 1_000_000, TransferOptions{Now: day.AddDate(0, 0, 1)})
	wantEqual(t, "ravi", 6_000_000, balance(t, s, "ravi"))
}

func TestIncomingMoneyDoesNotCount(t *testing.T) {
	startTask4(t)
	s := makeStore(map[string]int64{"asha": 10_000_000, "ravi": 10_000_000})
	Transfer(s, "ravi", "asha", 5_000_000, TransferOptions{Now: day})
	Transfer(s, "asha", "ravi", 5_000_000, TransferOptions{Now: day})
	wantEqual(t, "ravi", 10_000_000-5_000_000-2_500+5_000_000, balance(t, s, "ravi"))
}
