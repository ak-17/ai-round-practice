package bank;

/** Tiny assertion helpers, so the tests need nothing but the JDK. */
final class Assert {
    private Assert() {}

    static void assertEquals(long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError("expected " + expected + " but was " + actual);
        }
    }

    static void assertThrows(Class<? extends Throwable> type, Runnable code) {
        try {
            code.run();
        } catch (Throwable t) {
            if (type.isInstance(t)) {
                return;
            }
            throw new AssertionError("expected " + type.getSimpleName() + " but got " + t);
        }
        throw new AssertionError("expected " + type.getSimpleName() + " but nothing was thrown");
    }

    static Store makeStore(Object... idsAndBalances) {
        Store store = new Store();
        for (int i = 0; i < idsAndBalances.length; i += 2) {
            String id = (String) idsAndBalances[i];
            long balance = ((Number) idsAndBalances[i + 1]).longValue();
            store.add(new Account(id, id, balance));
        }
        return store;
    }
}
