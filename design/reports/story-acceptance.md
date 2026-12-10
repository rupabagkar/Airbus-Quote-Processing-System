# Story acceptance check

19 not working · 22 working · 4 not checkable · 25 not checked

| Part | Kind | Story line | Result | What happened |
|---|---|---|---|---|
| #198 | action | Click > View Alternates -> GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates | not working | clicked "View Alternates", no GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates call; after filling 1 empty field beside it |
| #196 | nav | Discount Approvals -> Back to Availability & Pricing -> Availability and Pricing | working | opened /availability-pricing/RFQ-2026-04817 first; clicked "Back to Availability & Pricing" on /discount-approvals -> /availability-pricing/RFQ-2026-04817 (expected /availability-pricing/{rfqId}) |
| #196 | load | On Load > Page > Discount Approvals -> GET /api/v1/discount-approvals | working | GET /api/v1/discount-approvals called |
| #196 | error | Failure: Show the message 'Unable to load discount approvals. Please try again.' Keep the current filter and sort selections. Log the error and show a Retry button. | working | Retry calls the API again |
| #196 | filter | Filter status: Pending | working | "Pending" is shown first (clicking it again changes nothing); after "Approved", clicked "Pending": no new request (done on the screen); the rows shown changed (1 -> 7 rows) |
| #196 | filter | Filter status: Approved | working | clicked "Approved": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=requestedAt&sortOrder=asc&status=Approved; the rows shown changed (7 -> 1 rows) |
| #196 | filter | Filter status: Rejected | working | clicked "Rejected": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=requestedAt&sortOrder=asc&status=Rejected; the rows shown changed (7 -> 1 rows) |
| #196 | sort | Sortable column: requestedAt | not working | no visible control "requestedAt" on /discount-approvals |
| #196 | sort | Sortable column: customerName | not working | no visible control "customerName" on /discount-approvals |
| #196 | sort | Sortable column: discountPercent | not working | no visible control "discountPercent" on /discount-approvals |
| #196 | sort | Sortable column: contractDiscountPercent | not working | no visible control "contractDiscountPercent" on /discount-approvals |
| #196 | sort | Sortable column: status | not checkable | clicked "status": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=status&sortOrder=desc&status=Pending, but the server answered the same rows (see the V-Backend list check) |
| #196 | page | Pagination: server-side, 10 per page | not checkable | one page of records (Next has no next page) |
| #196 | action | Click > Approve or Reject -> POST /api/v1/discount-approvals/{approvalId}/decision | not working | no visible control "Approve" on /discount-approvals |
| #196 | action | Click > Approve or Reject -> POST /api/v1/discount-approvals/{approvalId}/decision | not working | no visible control "Reject" on /discount-approvals |
| #196 | load | On Load > Page > Discount Approvals -> GET /api/v1/users/me/permissions | working | GET /api/v1/users/me/permissions called |
| #196 | load | On Load > Page > Discount Approvals -> GET /api/v1/discount-approvals/summary | working | GET /api/v1/discount-approvals/summary called |
| #199 | load | On Load > Page > Part Resolution -> GET /api/v1/rfqs/{rfqId}/part-resolution | working | GET /api/v1/rfqs/{rfqId}/part-resolution called |
| #199 | filter | Filter matchStatus: Matched | not working | "Matched" is shown first (clicking it again changes nothing); after "Superseded", clicked "Matched": the request did not change and the rows shown stayed the same |
| #199 | filter | Filter matchStatus: Superseded | not working | "Superseded" is shown first (clicking it again changes nothing); after "Matched", clicked "Superseded": the request did not change and the rows shown stayed the same |
| #199 | filter | Filter matchStatus: No Match | not working | "No Match" is shown first (clicking it again changes nothing); after "Matched", clicked "No Match": the request did not change and the rows shown stayed the same |
| #199 | sort | Sortable column: lineNumber | not working | no visible control "lineNumber" on /part-resolution/RFQ-2026-04817 |
| #199 | sort | Sortable column: requestedPartNumber | not working | no visible control "requestedPartNumber" on /part-resolution/RFQ-2026-04817 |
| #199 | sort | Sortable column: quotedPartNumber | not working | no visible control "quotedPartNumber" on /part-resolution/RFQ-2026-04817 |
| #199 | sort | Sortable column: matchStatus | not working | no visible control "matchStatus" on /part-resolution/RFQ-2026-04817 |
| #199 | page | Pagination: client-side, 10 per page | not checkable | one page of records (Next has no next page) |
| #199 | load | On Load > Page > Part Resolution -> GET /api/v1/rfqs/{rfqId}/part-resolution/summary | working | GET /api/v1/rfqs/{rfqId}/part-resolution/summary called |
| #200 | load | On Load > Page > RFQ Detail -> GET /api/v1/rfqs/{rfqId}/aog-timer | working | GET /api/v1/rfqs/{rfqId}/aog-timer called |
| #200 | action | Click > Acknowledge AOG -> POST /api/v1/rfqs/{rfqId}/aog-acknowledgement | working | POST /api/v1/rfqs/RFQ-2026-04817/aog-acknowledgement sent |
| #201 | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs | working | GET /api/v1/rfqs called |
| #201 | filter | Filter classification: RFQ | working | "RFQ" is shown first (clicking it again changes nothing); after "Follow-up", clicked "RFQ": no new request (done on the screen); the rows shown changed (3 -> 4 rows) |
| #201 | filter | Filter classification: Follow-up | working | clicked "Follow-up": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=desc&classification=Follow-up; the rows shown changed (4 -> 3 rows) |
| #201 | filter | Filter classification: Non-RFQ | working | clicked "Non-RFQ": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=desc&classification=Non-RFQ; the rows shown changed (4 -> 2 rows) |
| #201 | sort | Sortable column: priority | working | clicked "priority": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| #201 | sort | Sortable column: receivedAt | not working | no visible control "receivedAt" on /analyst-queue |
| #201 | sort | Sortable column: customerName | not working | no visible control "customerName" on /analyst-queue |
| #201 | sort | Sortable column: channel | working | clicked "channel": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=channel&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| #201 | sort | Sortable column: status | working | clicked "status": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=status&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| #201 | page | Pagination: server-side, 25 per page | not checkable | one page of records (Next has no next page) |
| #201 | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs/summary | working | GET /api/v1/rfqs/summary called |
| #201 | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs/aog-pending | working | GET /api/v1/rfqs/aog-pending called |
| #202 | load | On Load > Page > Extracted Lines -> GET /api/v1/rfqs/{rfqId}/lines | working | GET /api/v1/rfqs/{rfqId}/lines called |
| #202 | filter | Filter reviewStatus: Needs Review | not working | "Needs Review" is shown first (clicking it again changes nothing); after "Confirmed", clicked "Needs Review": the request did not change and the rows shown stayed the same |
| #202 | filter | Filter reviewStatus: Confirmed | not working | "Confirmed" is shown first (clicking it again changes nothing); after "Needs Review", clicked "Confirmed": the request did not change and the rows shown stayed the same |
| #202 | sort | Sortable column: lineNumber | not working | no visible control "lineNumber" on /extracted-lines/RFQ-2026-04817 |
| #202 | sort | Sortable column: partNumber | not checked | time budget used up |
| #202 | sort | Sortable column: quantity | not checked | time budget used up |
| #202 | sort | Sortable column: confidenceScore | not checked | time budget used up |
| #202 | sort | Sortable column: reviewStatus | not checked | time budget used up |
| #202 | action | Click > Save Line -> PUT /api/v1/rfqs/{rfqId}/lines/{lineId} | not checked | time budget used up |
| #197 | load | On Load > Page > Availability & Pricing -> GET /api/v1/rfqs/{rfqId}/availability-pricing | not checked | time budget used up |
| #197 | filter | Filter priceSource: Contract | not checked | time budget used up |
| #197 | filter | Filter priceSource: List | not checked | time budget used up |
| #197 | sort | Sortable column: lineNumber | not checked | time budget used up |
| #197 | sort | Sortable column: quotedPartNumber | not checked | time budget used up |
| #197 | sort | Sortable column: warehouse | not checked | time budget used up |
| #197 | sort | Sortable column: conditionCode | not checked | time budget used up |
| #197 | sort | Sortable column: availableQuantity | not checked | time budget used up |
| #197 | sort | Sortable column: leadTimeDays | not checked | time budget used up |
| #197 | sort | Sortable column: unitPrice | not checked | time budget used up |
| #197 | page | Pagination: client-side, 6 per page | not checked | time budget used up |
| #197 | action | Click > Release Lines for Quoting -> POST /api/v1/rfqs/{rfqId}/release | not checked | time budget used up |
| #203 | load | On Load > Page > RFQ Detail -> GET /api/v1/rfqs/{rfqId} | not checked | time budget used up |
|  | route | Alternates at /alternates-panel | not checked | time budget used up |
|  | route | Discount Approvals at /discount-approvals | not checked | time budget used up |
|  | route | Availability and Pricing at /availability-pricing/{rfqId} | not checked | time budget used up |
|  | route | Part Resolution at /part-resolution/{rfqId} | not checked | time budget used up |
|  | route | RFQ Detail at /rfq-detail/{rfqId} | not checked | time budget used up |
|  | route | Analyst Queue at /analyst-queue | not checked | time budget used up |
|  | route | Extracted Lines at /extracted-lines/{rfqId} | not checked | time budget used up |

## Screen repairs

Each filter, sort or page click that did not work got one LLM repair, kept only when the click then worked.

| Story line | Result | Files | Why |
|---|---|---|---|
| Sortable column: requestedAt | unchanged |  | The shown regions contain only the column metadata (where requestedAt is already sortable: true) and a body cell's text markup; the table header rendering is not in any shown region and the state hook exposes no sort field/direction or sort handler (only columns, isLoading, error, visibleRows, row click, refresh and decision), so no clickable "requestedAt" control or ordering of visibleRows can be wired up without inventing names or editing code outside the regions. |
| Sortable column: customerName | unchanged |  | The shown regions only contain the column metadata (where customerName is already sortable: true) and a body cell render; the table header markup, any sort state/handler, and the code producing acAc2TableColumnsVisibleRows are not in the shown regions, so there is no line here to replace to render a clickable customerName sort control or reorder the rows. |
| Sortable column: discountPercent | unchanged |  | The shown regions contain only the column metadata (where discountPercent is already sortable: true) and a body cell render; neither the table header rendering nor any sort state/handler (e.g. a sort key/direction or a sort query parameter) is visible or imported here, so the missing sort control cannot be wired up without inventing names outside the regions. |
| Sortable column: contractDiscountPercent | unchanged |  | The shown regions contain only the column definition array and a body cell renderer — no table header markup and no sort state or sort handler (only row-click and refresh handlers are exposed), so there is no visible control to wire the contractDiscountPercent sort click to without inventing new state or files. |
| Filter matchStatus: Matched | unchanged |  | the screen's page was not found from the app's routes |
| Filter matchStatus: Superseded | unchanged |  | the screen's page was not found from the app's routes |
| Filter matchStatus: No Match | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: lineNumber | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: requestedPartNumber | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: quotedPartNumber | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: matchStatus | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: receivedAt | unchanged |  | The shown regions contain only the row cell markup, the column definitions and the fetch builder — the Analyst Queue table's header markup and the sort-state setter (e.g. the onClick that would set routineGroupSortState) are not in any region shown, so no clickable "Received" control can be added or wired without inventing code outside the given lines. |
| Sortable column: customerName | unchanged |  | The shown regions contain only a body cell, the column definitions (where customerName is already sortable:true) and the fetch that already sends sortBy/sortOrder from routineGroupSortState; the table header markup and its sort click handler are not in the regions shown, so the missing clickable control cannot be added here. |
| Filter reviewStatus: Needs Review | unchanged |  | the screen's page was not found from the app's routes |
| Filter reviewStatus: Confirmed | unchanged |  | the screen's page was not found from the app's routes |
| Sortable column: lineNumber | unchanged |  | the screen's page was not found from the app's routes |

## Controls no story line covers

Each shows "not connected" when clicked: add a story line (navigation, Trigger or filter) for the ones that should do something.

| Page | Controls |
|---|---|
| src/hooks/useAnalystQueuePageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, Mailbox, CustomerPortal |
| src/hooks/useAvailabilityPricingPageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, Hydraulic filter element, 5 lines ready, ·, 1 line held |
| src/hooks/useDecisionPageState.tsx | Contract discount, arrow-right, Requested discount, Updated 09 Dec 2026, 09:42 UTC, bell, MS, Dismiss, Review |
| src/hooks/useDiscountApprovalsPageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, Dismiss |
| src/hooks/useExtractedLinesPageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, alert, 1, 2 |
| src/hooks/usePartResolutionPageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, flag |
| src/hooks/useRfqDetailPageState.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, more-horizontal, Due 09 Dec 2026, 10:29 CET, 10:14 received, 35% of the 15-minute window elapsed, 10:29 due, alert |
| src/pages/AlternatesPanelPage.tsx | arrow-right, Updated 09 Dec 2026, 09:42 UTC, bell, MS, flag, Availability & Pricing |
| src/pages/EditLinePage.tsx | Updated 09 Dec 2026, 09:42 UTC, bell, MS, Part Resolution, alert, 1, 2 |
