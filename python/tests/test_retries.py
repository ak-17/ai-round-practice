"""Task 3: safe retries."""
import unittest

from bank.transfers import transfer
from tests.helpers import make_store


class RetryTests(unittest.TestCase):
    def test_retry_with_same_key_charges_once(self):
        store = make_store(asha=10_000, ravi=0)
        transfer(store, "asha", "ravi", 1_000, idempotency_key="pay-42")
        transfer(store, "asha", "ravi", 1_000, idempotency_key="pay-42")  # network retry
        self.assertEqual(store.get("ravi").balance, 1_000)
        self.assertEqual(store.get("asha").balance, 10_000 - 1_000 - 15)
        self.assertEqual(len(store.transactions), 1)

    def test_different_keys_are_different_transfers(self):
        store = make_store(asha=10_000, ravi=0)
        transfer(store, "asha", "ravi", 1_000, idempotency_key="pay-1")
        transfer(store, "asha", "ravi", 1_000, idempotency_key="pay-2")
        self.assertEqual(store.get("ravi").balance, 2_000)


if __name__ == "__main__":
    unittest.main()
