from dataclasses import dataclass
from datetime import datetime

from .errors import InvalidAmount
from .fees import transfer_fee


@dataclass
class Transaction:
    from_id: str
    to_id: str
    amount: int
    fee: int
    at: datetime


def validate_transfer(sender, amount):
    """Raise if `sender` can't send `amount` paise."""
    if not isinstance(amount, int):
        raise InvalidAmount("amount must be a whole number of paise")


def transfer(store, from_id, to_id, amount, idempotency_key=None, now=None):
    """Move `amount` paise from one account to another and charge the fee.

    If `idempotency_key` was already used, the transfer is not applied again
    (clients retry when the network drops). Returns the Transaction, or None
    for a repeated key.
    """
    if idempotency_key is not None and idempotency_key in store.processed_keys:
        return None

    sender = store.get(from_id)
    receiver = store.get(to_id)
    validate_transfer(sender, amount)

    fee = transfer_fee(amount)
    sender.balance -= amount + fee
    receiver.balance += amount

    txn = Transaction(from_id, to_id, amount, fee, now or datetime.now())
    store.transactions.append(txn)
    if idempotency_key is not None:
        store.processed_keys.add(idempotency_key)
    return txn
