package bank;

import static bank.Assert.*;

/** Task 1: transfers. */
class TransferTests {
    void testTransferMovesMoneyAndChargesFee() {
        Store store = makeStore("asha", 10_000, "ravi", 0);
        Transfers.transfer(store, "asha", "ravi", 5_000);
        assertEquals(5_000, store.get("ravi").getBalance());
        assertEquals(10_000 - 5_000 - 75, store.get("asha").getBalance());
    }

    void testTransferInsufficientFunds() {
        Store store = makeStore("asha", 1_000, "ravi", 0);
        assertThrows(InsufficientFundsException.class, () -> Transfers.transfer(store, "asha", "ravi", 5_000));
        assertEquals(1_000, store.get("asha").getBalance());
        assertEquals(0, store.get("ravi").getBalance());
    }

    void testRejectsZeroAndNegativeAmounts() {
        for (int amount : new int[] {0, -50_000}) {
            Store store = makeStore("asha", 10_000, "ravi", 10_000);
            assertThrows(InvalidAmountException.class, () -> Transfers.transfer(store, "asha", "ravi", amount));
            assertEquals(10_000, store.get("asha").getBalance());
            assertEquals(10_000, store.get("ravi").getBalance());
        }
    }

    void testUnknownAccount() {
        Store store = makeStore("asha", 10_000);
        assertThrows(AccountNotFoundException.class, () -> Transfers.transfer(store, "asha", "nobody", 1_000));
    }
}
