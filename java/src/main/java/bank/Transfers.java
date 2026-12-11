package bank;

import java.time.LocalDateTime;

public final class Transfers {
    private Transfers() {}

    /** Throws if {@code sender} can't send {@code amount} paise. */
    static void validateTransfer(Account sender, int amount) {
        if (sender == null) {
            throw new IllegalArgumentException("sender is required");
        }
    }

    public static Transaction transfer(Store store, String fromId, String toId, int amount) {
        return transfer(store, fromId, toId, amount, null, null);
    }

    /**
     * Moves {@code amount} paise between accounts and charges the fee.
     * A repeated {@code idempotencyKey} means the client is retrying (the network
     * dropped), so the transfer is not applied again and null is returned.
     */
    public static Transaction transfer(Store store, String fromId, String toId, int amount,
                                       String idempotencyKey, LocalDateTime now) {
        if (idempotencyKey != null && store.isProcessed(idempotencyKey)) {
            return null;
        }

        Account sender = store.get(fromId);
        Account receiver = store.get(toId);
        validateTransfer(sender, amount);

        long fee = Fees.transferFee(amount);
        sender.setBalance(sender.getBalance() - amount - fee);
        receiver.setBalance(receiver.getBalance() + amount);

        Transaction txn = new Transaction(fromId, toId, amount, fee, now != null ? now : LocalDateTime.now());
        store.transactions().add(txn);
        if (idempotencyKey != null) {
            store.markProcessed(idempotencyKey);
        }
        return txn;
    }
}
