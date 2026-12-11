package bank

// Task 3: safe retries.

import "testing"

func TestRetryWithSameKeyChargesOnce(t *testing.T) {
	s := makeStore(map[string]int64{"asha": 10_000, "ravi": 0})
	opts := TransferOptions{IdempotencyKey: "pay-42"}
	if _, err := Transfer(s, "asha", "ravi", 1_000, opts); err != nil {
		t.Fatal(err)
	}
	if _, err := Transfer(s, "asha", "ravi", 1_000, opts); err != nil { // network retry
		t.Fatal(err)
	}
	wantEqual(t, "ravi", 1_000, balance(t, s, "ravi"))
	wantEqual(t, "asha", 10_000-1_000-15, balance(t, s, "asha"))
	wantEqual(t, "transactions", 1, int64(len(s.Transactions)))
}

func TestDifferentKeysAreDifferentTransfers(t *testing.T) {
	s := makeStore(map[string]int64{"asha": 10_000, "ravi": 0})
	Transfer(s, "asha", "ravi", 1_000, TransferOptions{IdempotencyKey: "pay-1"})
	Transfer(s, "asha", "ravi", 1_000, TransferOptions{IdempotencyKey: "pay-2"})
	wantEqual(t, "ravi", 2_000, balance(t, s, "ravi"))
}
