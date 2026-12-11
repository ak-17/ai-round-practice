"""Task 1: transfers."""
import unittest

from bank.errors import AccountNotFound, InsufficientFunds, InvalidAmount
from bank.transfers import transfer
from tests.helpers import make_store


class TransferTests(unittest.TestCase):
    def test_transfer_moves_money_and_charges_fee(self):
        store = make_store(asha=10_000, ravi=0)
        transfer(store, "asha", "ravi", 5_000)
        self.assertEqual(store.get("ravi").balance, 5_000)
        self.assertEqual(store.get("asha").balance, 10_000 - 5_000 - 75)

    def test_transfer_insufficient_funds(self):
        store = make_store(asha=1_000, ravi=0)
        with self.assertRaises(InsufficientFunds):
            transfer(store, "asha", "ravi", 5_000)
        self.assertEqual(store.get("asha").balance, 1_000)
        self.assertEqual(store.get("ravi").balance, 0)

    def test_rejects_zero_and_negative_amounts(self):
        store = make_store(asha=10_000, ravi=10_000)
        for amount in (0, -50_000):
            with self.subTest(amount=amount):
                with self.assertRaises(InvalidAmount):
                    transfer(store, "asha", "ravi", amount)
        self.assertEqual(store.get("asha").balance, 10_000)
        self.assertEqual(store.get("ravi").balance, 10_000)

    def test_unknown_account(self):
        store = make_store(asha=10_000)
        with self.assertRaises(AccountNotFound):
            transfer(store, "asha", "nobody", 1_000)


if __name__ == "__main__":
    unittest.main()
