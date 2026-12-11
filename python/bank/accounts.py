from dataclasses import dataclass

from .errors import AccountNotFound


@dataclass
class Account:
    id: str
    owner: str
    balance: int = 0  # in paise (₹1 = 100 paise)


class AccountStore:
    """In-memory store for accounts, transactions and processed transfer keys."""

    def __init__(self):
        self._accounts = {}
        self._processed = set()
        self.transactions = []

    def add(self, account):
        self._accounts[account.id] = account
        return account

    def get(self, account_id):
        try:
            return self._accounts[account_id]
        except KeyError:
            raise AccountNotFound(account_id) from None

    @property
    def processed_keys(self):
        """Idempotency keys of transfers that already went through."""
        return set(self._processed)
