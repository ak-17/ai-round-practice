package bank

// Task 2: fees.

import "testing"

func TestSimpleFee(t *testing.T) {
	wantEqual(t, "fee(1000)", 15, TransferFee(1_000))
}

func TestFeeRoundsHalfUp(t *testing.T) {
	wantEqual(t, "fee(1100)", 17, TransferFee(1_100)) // 16.5 paise → 17
	wantEqual(t, "fee(300)", 5, TransferFee(300))     // 4.5 paise → 5
}

func TestFeeRoundsDownBelowHalf(t *testing.T) {
	wantEqual(t, "fee(1010)", 15, TransferFee(1_010)) // 15.15 paise → 15
}

func TestFeeIsCapped(t *testing.T) {
	wantEqual(t, "fee(1000000)", 2_500, TransferFee(1_000_000))
	wantEqual(t, "fee(200000000)", 2_500, TransferFee(200_000_000)) // a ₹20 lakh transfer
}
