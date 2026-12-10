# Visual Render Validation Report
Generated: 2026-12-10T16:45:13.422Z


## Summary
| Metric | Value |
|--------|-------|
| Screens validated | 4 |
| Passing | 0 |
| Failing | 4 |
| Severe | 0 |
| Skipped (no design image) | 0 |
| Identity/duplicate-render errors | 0 |
| Average fidelity score | 92.4% |
| Fidelity threshold | 99% |
| **Overall status** | **WARN** |

## Per-Screen Results
| Screen | Route | Status | Fidelity | Diff Ratio | Issues |
|--------|-------|--------|----------|------------|--------|
| 01 · Analyst Queue | /analyst-queue | ⚠ FAIL — 90.6% | 90.6% | 9.4% | 0 |
| 02 · RFQ Detail | /rfq-detail | ○ NOT COMPARED | — | — | 0 |
| 03 · Extracted Lines | /extracted-lines | ○ NOT COMPARED | — | — | 0 |
| 03 · Edit Line | /edit-line | ⚠ FAIL — 96.4% | 96.4% | 3.6% | 0 |
| 04 · Part Resolution | /part-resolution | ○ NOT COMPARED | — | — | 0 |
| 04 · Alternates Panel | /alternates-panel | ⚠ FAIL — 96.2% | 96.2% | 3.8% | 0 |
| 05 · Availability & Pricing | /availability-pricing | ○ NOT COMPARED | — | — | 0 |
| 06 · Discount Approvals | /discount-approvals | ⚠ FAIL — 86.3% | 86.3% | 13.7% | 0 |
| 06 · Decision | /decision | ○ NOT COMPARED | — | — | 0 |



## How to interpret
- **Fidelity score**: 1 - diffRatio. Higher = more visually similar to design. Threshold: 99%.
- **Diff ratio**: Fraction of pixels that differ between design and render. Lower = better.
- **Rendered screenshots**: `design/screenshots/rendered/<page>.png`
- **Diff overlays**: `design/screenshots/rendered/<page>-diff.png` (red pixels = differences)
