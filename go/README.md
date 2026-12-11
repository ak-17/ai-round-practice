# Go version
Go 1.21+, standard library only.
```bash
cd go
go test ./...        # starting point: failing tests in tasks 1–3, task 4 skipped
go test -v ./...     # see each test
```
Tasks start in `bank/transfers_test.go`, `bank/fees_test.go`, `bank/retries_test.go`, `bank/daily_limit_test.go`.
Task 4: set `task4Enabled = true`. Done = `ok` with no skips (`go test -v ./...`).
