package bank;

import static bank.Assert.*;

import java.time.LocalDateTime;

/** Task 4 (feature): daily limit. Delete the SKIP line when you start. */
class DailyLimitTests {
    static final String SKIP = "Task 4: delete this line when you start the feature";

    static final LocalDateTime DAY = LocalDateTime.of(2027, 1, 15, 10, 0);

    void testCanSendUpToTheLimit() {
        Store store = makeStore("asha", 10_000_000, "ravi", 0);
        Transfers.transfer(store, "asha", "ravi", 3_000_000, null, DAY);
        Transfers.transfer(store, "asha", "ravi", 2_000_000, null, DAY.plusHours(2));
        assertEquals(5_000_000, store.get("ravi").getBalance());
    }

    void testBlocksTransferOverTheLimit() {
        Store store = makeStore("asha", 10_000_000, "ravi", 0);
        Transfers.transfer(store, "asha", "ravi", 4_000_000, null, DAY);
        assertThrows(DailyLimitExceededException.class,
                () -> Transfers.transfer(store, "asha", "ravi", 1_500_000, null, DAY.plusHours(1)));
        assertEquals(4_000_000, store.get("ravi").getBalance());
    }

    void testLimitResetsNextDay() {
        Store store = makeStore("asha", 10_000_000, "ravi", 0);
        Transfers.transfer(store, "asha", "ravi", 5_000_000, null, DAY);
        Transfers.transfer(store, "asha", "ravi", 1_000_000, null, DAY.plusDays(1));
        assertEquals(6_000_000, store.get("ravi").getBalance());
    }

    void testIncomingMoneyDoesNotCount() {
        Store store = makeStore("asha", 10_000_000, "ravi", 10_000_000);
        Transfers.transfer(store, "ravi", "asha", 5_000_000, null, DAY);
        Transfers.transfer(store, "asha", "ravi", 5_000_000, null, DAY);
        assertEquals(10_000_000 - 5_000_000 - 2_500 + 5_000_000, store.get("ravi").getBalance());
    }
}
