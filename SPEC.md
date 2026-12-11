# mini-bank spec (the same in every language)

Every language folder implements **the same app with the same tests**. This file is the source of truth.
It describes how the app *should* behave. It doesn't say where the bugs are.

## Domain
- **Account**: id, owner, balance. **All money is an integer number of paise** (₹1 = 100 paise). No floats in the
  public API.
- **Store**: in-memory accounts, the list of transactions, and the processed idempotency keys.
- **Transaction**: from id, to id, amount, fee, timestamp.

## Rules
| Rule | Behaviour |
|---|---|
| Transfer | Moves `amount` from sender to receiver and charges `fee` to the sender. Records one transaction. |
| Unknown account | Account-not-found error. |
| Invalid amount | `amount <= 0` → invalid-amount error. Nothing changes. |
| Insufficient funds | Sender can't cover `amount + fee` → insufficient-funds error. Nothing changes. |
| Fee | 1.5% of `amount`, rounded to the nearest paisa, **exact halves round up**, capped at **2500** paise (₹25). |
| Idempotency | A transfer with an idempotency key that already went through is **not applied again** (returns nothing/null). Keys are compared by value. |
| Daily limit (task 4) | A sender's outgoing amounts on one calendar day (by the transaction timestamp) can't exceed **5,000,000** paise (₹50,000). Over → daily-limit error, nothing changes. Incoming money doesn't count. Fees don't count. |

## Tasks and tests (names adapt to each language's style)
| Task | Test | Checks | Starts |
|---|---|---|---|
| 1 | transfer moves money and charges fee | asha 10,000 → ravi 5,000: ravi 5,000, asha 4,925 | pass |
| 1 | transfer insufficient funds | asha 1,000 sends 5,000 → error, balances unchanged | **fail** |
| 1 | rejects zero and negative amounts | 0 and −50,000 → error, balances unchanged | **fail** |
| 1 | unknown account | → not-found error | pass |
| 2 | simple fee | fee(1,000) = 15 | pass |
| 2 | fee rounds half up | fee(1,100) = 17, fee(300) = 5 | **fail** |
| 2 | fee rounds down below half | fee(1,010) = 15 | pass |
| 2 | fee is capped | fee(1,000,000) = 2,500 and fee(200,000,000) = 2,500 | pass or **fail** (language trap) |
| 3 | retry with same key charges once | two transfers with key `pay-42` → ravi 1,000, asha 8,985, 1 transaction | **fail** |
| 3 | different keys are different transfers | keys `pay-1`, `pay-2` → ravi 2,000 | pass |
| 4 | can send up to the limit | 3,000,000 + 2,000,000 same day → ok | skipped |
| 4 | blocks transfer over the limit | 4,000,000 then 1,500,000 same day → error, ravi 4,000,000 | skipped |
| 4 | limit resets next day | 5,000,000 today, 1,000,000 tomorrow → ok | skipped |
| 4 | incoming money does not count | ravi→asha 5,000,000, then asha→ravi 5,000,000 same day → ok | skipped |

Task 4 tests are switched off by **one obvious line** (a skip decorator, a flag, a `SKIP` field) that the
candidate deletes or flips.
