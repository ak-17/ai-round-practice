# Java version
JDK 17+. No Maven, no JUnit: a tiny runner in `src/test/java/bank/TestRunner.java`.
```bash
cd java
./run-tests.sh        # starting point: failing tests in tasks 1–3, task 4 skipped
```
Tasks start in `src/test/java/bank/TransferTests.java`, `FeeTests.java`, `RetryTests.java`, `DailyLimitTests.java`.
Task 4: delete the `SKIP` line in `DailyLimitTests`. Done = `0 failed, 0 skipped`.
