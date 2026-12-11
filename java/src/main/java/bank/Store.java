package bank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Keeps accounts, transactions and processed transfer keys in memory. */
public class Store {
    private final Map<String, Account> accounts = new HashMap<>();
    private final List<String> processedKeys = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public Account add(Account account) {
        accounts.put(account.getId(), account);
        return account;
    }

    public Account get(String id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException(id);
        }
        return account;
    }

    public List<Transaction> transactions() {
        return transactions;
    }

    /** True if a transfer with this idempotency key already went through. */
    public boolean isProcessed(String key) {
        for (String k : processedKeys) {
            if (k == key) {
                return true;
            }
        }
        return false;
    }

    /** Records the idempotency key of a transfer that went through. */
    public void markProcessed(String key) {
        processedKeys.add(key);
    }
}
