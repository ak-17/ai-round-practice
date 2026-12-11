"""Task 4 (feature): daily limit. Delete the @unittest.skip line when you start."""
import unittest
from datetime import datetime, timedelta

from bank.errors import DailyLimitExceeded
from bank.transfers import transfer
from tests.helpers import make_store

DAY = datetime(2027, 1, 15, 10, 0)


@unittest.skip("Task 4: delete this line when you start the feature")
class DailyLimitTests(unittest.TestCase):
    def test_can_send_up_to_the_limit(self):
        store = make_store(asha=10_000_000, ravi=0)
        transfer(store, "asha", "ravi", 3_000_000, now=DAY)
        transfer(store, "asha", "ravi", 2_000_000, now=DAY + timedelta(hours=2))
        self.assertEqual(store.get("ravi").balance, 5_000_000)

    def test_blocks_transfer_over_the_limit(self):
        store = make_store(asha=10_000_000, ravi=0)
        transfer(store, "asha", "ravi", 4_000_000, now=DAY)
        with self.assertRaises(DailyLimitExceeded):
            transfer(store, "asha", "ravi", 1_500_000, now=DAY + timedelta(hours=1))
        self.assertEqual(store.get("ravi").balance, 4_000_000)

    def test_limit_resets_next_day(self):
        store = make_store(asha=10_000_000, ravi=0)
        transfer(store, "asha", "ravi", 5_000_000, now=DAY)
        transfer(store, "asha", "ravi", 1_000_000, now=DAY + timedelta(days=1))
        self.assertEqual(store.get("ravi").balance, 6_000_000)

    def test_incoming_money_does_not_count(self):
        store = make_store(asha=10_000_000, ravi=10_000_000)
        transfer(store, "ravi", "asha", 5_000_000, now=DAY)
        transfer(store, "asha", "ravi", 5_000_000, now=DAY)
        self.assertEqual(store.get("ravi").balance, 10_000_000 - 5_000_000 - 2_500 + 5_000_000)


if __name__ == "__main__":
    unittest.main()
