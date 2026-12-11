package bank;

/** Base class for every error the bank throws. */
public class BankException extends RuntimeException {
    public BankException(String message) { super(message); }
}
