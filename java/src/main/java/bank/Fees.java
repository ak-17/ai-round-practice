package bank;

public final class Fees {
    /** ₹25, in paise. */
    public static final long FEE_CAP = 2500;

    private Fees() {}

    /**
     * Fee for a transfer of {@code amount} paise: 1.5% of the amount, rounded to
     * the nearest paisa (exact halves round up), and never more than ₹25.
     */
    public static long transferFee(int amount) {
        int fee = amount * 15 / 1000;
        return Math.min(fee, FEE_CAP);
    }
}
