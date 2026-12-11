package bank;

import static bank.Assert.*;

/** Task 2: fees. */
class FeeTests {
    void testSimpleFee() {
        assertEquals(15, Fees.transferFee(1_000));
    }

    void testFeeRoundsHalfUp() {
        assertEquals(17, Fees.transferFee(1_100)); // 16.5 paise → 17
        assertEquals(5, Fees.transferFee(300)); // 4.5 paise → 5
    }

    void testFeeRoundsDownBelowHalf() {
        assertEquals(15, Fees.transferFee(1_010)); // 15.15 paise → 15
    }

    void testFeeIsCapped() {
        assertEquals(2_500, Fees.transferFee(1_000_000));
        assertEquals(2_500, Fees.transferFee(200_000_000)); // a ₹20 lakh transfer
    }
}
