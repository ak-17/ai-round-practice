package bank;

import static bank.Assert.*;

/** Task 3: safe retries. */
class RetryTests {
    void testRetryWithSameKeyChargesOnce() {
        Store store = makeStore("asha", 10_000, "ravi", 0);
        int orderId = 42;
        // Each request arrives over the network, so each key is a fresh String.
        Transfers.transfer(store, "asha", "ravi", 1_000, "pay-" + orderId, null);
        Transfers.transfer(store, "asha", "ravi", 1_000, "pay-" + orderId, null); // network retry
        assertEquals(1_000, store.get("ravi").getBalance());
        assertEquals(10_000 - 1_000 - 15, store.get("asha").getBalance());
        assertEquals(1, store.transactions().size());
    }

    void testDifferentKeysAreDifferentTransfers() {
        Store store = makeStore("asha", 10_000, "ravi", 0);
        Transfers.transfer(store, "asha", "ravi", 1_000, "pay-1", null);
        Transfers.transfer(store, "asha", "ravi", 1_000, "pay-2", null);
        assertEquals(2_000, store.get("ravi").getBalance());
    }
}
