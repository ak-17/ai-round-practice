# AI-Assisted Coding Round: Practice Repo

Amazon, Microsoft, Google, Walmart and others now have a coding round where you **can use an AI assistant**
(Copilot, Claude, ChatGPT, Gemini). People still fail it, because the round grades **how you drive the AI**, not
whether code appears.

This repo is a small banking app with failing tests, like the repo round. The same app is in several languages.

▶️ Video walkthrough: **https://youtu.be/hcR1Lsk9YVI** (premieres Sat 12 Dec 2026)

## Pick a language, ideally one you *don't* know
In real rounds you may get a framework or language you've never used. Fixing code in an unfamiliar language,
by reading functions, types and tests, is the real skill. The AI can explain syntax; you have to understand
the code.

| Language | Folder | Run the tests | Needs |
|---|---|---|---|
| Python | [`python/`](python/) | `python -m unittest` | Python 3.10+ |
| Go | [`go/`](go/) | `go test ./...` | Go 1.21+ |
| Java | [`java/`](java/) | `./run-tests.sh` | JDK 17+ |

Each language has **the same tasks and tests** ([SPEC.md](SPEC.md)), but **its own traps**: the bug in each
language is a mistake that's easy to miss if you don't know that language. Your language isn't here?
[Port it](CONTRIBUTING.md).

## Rules (make it feel real)
1. **Set a 45-minute timer.**
2. Use any AI assistant you like, but **don't paste the whole repo and say "make the tests pass"**.
3. **Talk out loud** the whole time, or record your screen and voice. The narration is half the score.
4. Don't read every file first. Start from a failing test.

## The loop to practise
1. **Restate + ask:** say the task in one sentence. (In a real round, ask: "How much AI do you want me to use?")
2. **Start from the failing test:** run it, read what it expects, and use the AI as a **map**
   ("explain what this function does, don't change anything").
3. **Small prompt + done condition:** "change only X, don't touch other files, done when test Y passes."
4. **Challenge the fix:** read the diff, say if you agree and why, look for what it missed, run **all** tests.

## Tasks (do them in order)
| # | Type | What | Level |
|---|---|---|---|
| 1 | Bug | Transfers: two tests fail | Easy, but there's a trap |
| 2 | Bug | Fees: rounding | Medium: the obvious fix may not work |
| 3 | Bug | Retries charge twice | Harder: the bug isn't where you'd look first |
| 4 | Feature | ₹50,000 daily limit on outgoing transfers | Turn its tests on (see the folder README) |

Done = every test passes and nothing is skipped.

## Score yourself (after the timer)
- [ ] I said the task back before prompting
- [ ] I opened a failing test before reading other files
- [ ] Every prompt asked for one small change
- [ ] I caught at least one mistake in the AI's code, and said why it was wrong
- [ ] I ran all the tests after each fix, not just the one I was fixing
- [ ] I could explain every line I kept, even in a language I don't know

## Contribute
- **Port it to your language** (Rust, Node, C#, Kotlin, C++…) or **add a new bug**: see [CONTRIBUTING.md](CONTRIBUTING.md).
- Contributors are credited below.

## If this helped
⭐ **Star the repo** so others preparing find it, and **fork it** to keep your own practice log.
More videos on engineering interviews and AI: [According to Akshaya](https://www.youtube.com/@accordingtoakshaya).

## Notes
- All amounts are in **paise** (₹1 = 100 paise).
- The bugs are written for practice. Candidates describe the real rounds in public interview-experience posts;
  this isn't a leaked question.

## Contributors
- Python, Go, Java: According to Akshaya

MIT licensed.
