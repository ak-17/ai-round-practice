class BankError(Exception):
    """Base class for every error the bank raises."""


class AccountNotFound(BankError):
    pass


class InvalidAmount(BankError):
    pass


class InsufficientFunds(BankError):
    pass


class DailyLimitExceeded(BankError):
    pass
