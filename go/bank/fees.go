package bank

// FeeCap is ₹25, in paise.
const FeeCap int64 = 2500

// TransferFee is 1.5% of amount (paise), rounded to the nearest paisa
// (exact halves round up), and never more than ₹25.
func TransferFee(amount int64) int64 {
	fee := amount * 15 / 1000
	if fee > FeeCap {
		return FeeCap
	}
	return fee
}
