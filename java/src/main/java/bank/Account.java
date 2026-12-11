package bank;

/** A bank account. Balances are in paise (₹1 = 100 paise). */
public class Account {
    private final String id;
    private final String owner;
    private long balance;

    public Account(String id, String owner, long balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public String getId() { return id; }
    public String getOwner() { return owner; }
    public long getBalance() { return balance; }
    void setBalance(long balance) { this.balance = balance; }
}
