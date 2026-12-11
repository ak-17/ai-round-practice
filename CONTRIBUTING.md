# Contributing

Two ways to help: **port mini-bank to a new language**, or **add a new bug**.

## Port to a new language
Open a PR that adds one folder named after the language (`rust/`, `node/`, `csharp/`, `kotlin/`…).

**Must have**
1. **Same app, same tests.** Implement everything in [SPEC.md](SPEC.md): same domain, same rules, same 14 tests
   with the same values, names in your language's normal style. Money is integer paise.
2. **Standard toolchain only.** Nothing beyond what the language installs with (e.g. `go test`, the JDK,
   `node --test`, `cargo test`). No package downloads to run the tests. One command to run them.
3. **Same starting state.** Task 1: the same two failing tests. Task 3: the retry test fails. Task 4: all four
   tests skipped by one obvious switch. Every other test passes.
4. **A trap native to your language** for tasks 2 and 3: a mistake people who don't know the language would
   miss, and which a quick, plausible AI fix doesn't solve. Examples so far: Python's banker's rounding, Go's
   value receivers and integer division, Java's `int` overflow and `==` on Strings. The bug must look like
   real code, not a puzzle: no comments pointing at it, no odd names.
5. **Small and readable.** About 5 source files and 5 test files, like the existing folders. A reader should
   understand the layout in 2 minutes.
6. **A folder README** with the same 4 parts as `go/README.md`: version, run command, where each task starts,
   how to turn on task 4.
7. **Proof it's solvable.** In the PR description (not in the repo), paste the output before your fix and
   after a reference fix where everything passes. Never commit solutions.

**Layout**
```
<language>/
  README.md
  <source files>   accounts/store · fees · transfers · errors
  <test files>     transfers · fees · retries · daily_limit (+ a small helper)
```

Then add a row to the language table in the main README.

## Add a new bug (task 5+)
1. Add it to **every** language folder you can, or open an issue with the spec so others can port it.
2. Add the rule to SPEC.md and the test rows to its table.
3. One failing test, and a realistic bug (the kind you'd find in a real codebase).
4. Say in the PR what the trap is, so reviewers can check it. Credit goes in the README.

## Style
- Plain, normal code for the language. The repo is practice for reading code you didn't write.
- Errors: one per rule (not found, invalid amount, insufficient funds, daily limit).
- Keep tests deterministic: pass explicit timestamps in task 4.
