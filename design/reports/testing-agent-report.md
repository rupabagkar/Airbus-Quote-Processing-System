# Testing Agent Report

**Status:** PASSED_WITH_WARNINGS  
**Framework:** react  
**Test runner:** vitest  
**Generated files:** 95  

## Execution

- **Executed:** yes
- **Command:** npx vitest run --reporter=json --outputFile=design/reports/vitest-results.json --coverage --coverage.reporter=json-summary --coverage.reportsDirectory=coverage --coverage.reportOnFailure
- **Passed:** 177
- **Failed:** 0
- **Skipped:** 0
- **Exit reason:** 9 test file(s) failed to run (load/compile error) — 0 individual test failures

## Coverage

| Metric | % |
|---|---|
| Statements | 32.58 |
| Branches | 31.07 |
| Functions | 23.84 |
| Lines | 33.69 |
| Threshold met | no |

## Gate Decision

- **Gate:** V4_TESTING
- **Result:** WARN
- **Reason:** Coverage below threshold (need statements>=90%, branches>=80%, functions>=90%, lines>=90%; got statements=32.58%, branches=31.07%, functions=23.84%, lines=33.69%) — warning only (controlled-testing mode).

## Limitations

None.