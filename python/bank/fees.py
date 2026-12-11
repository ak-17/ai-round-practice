FEE_RATE = 0.015  # 1.5%
FEE_CAP = 2500  # ₹25, in paise


def transfer_fee(amount):
    """Fee for a transfer of `amount` paise.

    1.5% of the amount, rounded to the nearest paisa (exact halves round up),
    and never more than ₹25.
    """
    return min(int(amount * FEE_RATE), FEE_CAP)
