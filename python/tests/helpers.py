from bank.accounts import Account, AccountStore


def make_store(**balances):
    """make_store(asha=10_000, ravi=0) → store with those accounts (balances in paise)."""
    store = AccountStore()
    for name, balance in balances.items():
        store.add(Account(id=name, owner=name.title(), balance=balance))
    return store
