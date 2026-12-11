"""Task 2: fees."""
import unittest

from bank.fees import transfer_fee


class FeeTests(unittest.TestCase):
    def test_simple_fee(self):
        self.assertEqual(transfer_fee(1_000), 15)

    def test_fee_rounds_half_up(self):
        self.assertEqual(transfer_fee(1_100), 17)  # 16.5 paise → 17
        self.assertEqual(transfer_fee(300), 5)  # 4.5 paise → 5

    def test_fee_rounds_down_below_half(self):
        self.assertEqual(transfer_fee(1_010), 15)  # 15.15 paise → 15

    def test_fee_is_capped(self):
        self.assertEqual(transfer_fee(1_000_000), 2_500)
        self.assertEqual(transfer_fee(200_000_000), 2_500)  # a ₹20 lakh transfer


if __name__ == "__main__":
    unittest.main()
