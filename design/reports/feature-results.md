# Feature results

35 working · 0 repaired · 21 not working · 7 not checkable

Not working first. "Repaired" means an LLM repair in this run made it work (the files it changed are in story-acceptance.md and backend-contract-check.json).

| Side | Kind | Feature | Result | What happened |
|---|---|---|---|---|
| screen | sort | Sortable column: partNumber | not checked | time budget used up |
| screen | sort | Sortable column: quantity | not checked | time budget used up |
| screen | sort | Sortable column: confidenceScore | not checked | time budget used up |
| screen | sort | Sortable column: reviewStatus | not checked | time budget used up |
| screen | action | Click > Save Line -> PUT /api/v1/rfqs/{rfqId}/lines/{lineId} | not checked | time budget used up |
| screen | load | On Load > Page > Availability & Pricing -> GET /api/v1/rfqs/{rfqId}/availability-pricing | not checked | time budget used up |
| screen | filter | Filter priceSource: Contract | not checked | time budget used up |
| screen | filter | Filter priceSource: List | not checked | time budget used up |
| screen | sort | Sortable column: lineNumber | not checked | time budget used up |
| screen | sort | Sortable column: quotedPartNumber | not checked | time budget used up |
| screen | sort | Sortable column: warehouse | not checked | time budget used up |
| screen | sort | Sortable column: conditionCode | not checked | time budget used up |
| screen | sort | Sortable column: availableQuantity | not checked | time budget used up |
| screen | sort | Sortable column: leadTimeDays | not checked | time budget used up |
| screen | sort | Sortable column: unitPrice | not checked | time budget used up |
| screen | page | Pagination: client-side, 6 per page | not checked | time budget used up |
| screen | action | Click > Release Lines for Quoting -> POST /api/v1/rfqs/{rfqId}/release | not checked | time budget used up |
| screen | load | On Load > Page > RFQ Detail -> GET /api/v1/rfqs/{rfqId} | not checked | time budget used up |
| screen | route | Alternates at /alternates-panel | not checked | time budget used up |
| screen | route | Discount Approvals at /discount-approvals | not checked | time budget used up |
| screen | route | Availability and Pricing at /availability-pricing/{rfqId} | not checked | time budget used up |
| screen | route | Part Resolution at /part-resolution/{rfqId} | not checked | time budget used up |
| screen | route | RFQ Detail at /rfq-detail/{rfqId} | not checked | time budget used up |
| screen | route | Analyst Queue at /analyst-queue | not checked | time budget used up |
| screen | route | Extracted Lines at /extracted-lines/{rfqId} | not checked | time budget used up |
| backend | get | get GET /api/v1/rfqs/{rfqId} | not working | it lacks senderEmail, body, readableAttachments, attachments |
| backend | list | list GET /api/v1/rfqs/aog-pending | not working | its rows lack partNumber, remainingSeconds |
| screen | action | Click > View Alternates -> GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates | not working | clicked "View Alternates", no GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates call; after filling 1 empty field beside it |
| screen | sort | Sortable column: requestedAt | not working | no visible control "requestedAt" on /discount-approvals |
| screen | sort | Sortable column: customerName | not working | no visible control "customerName" on /discount-approvals |
| screen | sort | Sortable column: discountPercent | not working | no visible control "discountPercent" on /discount-approvals |
| screen | sort | Sortable column: contractDiscountPercent | not working | no visible control "contractDiscountPercent" on /discount-approvals |
| screen | action | Click > Approve or Reject -> POST /api/v1/discount-approvals/{approvalId}/decision | not working | no visible control "Approve" on /discount-approvals |
| screen | action | Click > Approve or Reject -> POST /api/v1/discount-approvals/{approvalId}/decision | not working | no visible control "Reject" on /discount-approvals |
| screen | filter | Filter matchStatus: Matched | not working | "Matched" is shown first (clicking it again changes nothing); after "Superseded", clicked "Matched": the request did not change and the rows shown stayed the same |
| screen | filter | Filter matchStatus: Superseded | not working | "Superseded" is shown first (clicking it again changes nothing); after "Matched", clicked "Superseded": the request did not change and the rows shown stayed the same |
| screen | filter | Filter matchStatus: No Match | not working | "No Match" is shown first (clicking it again changes nothing); after "Matched", clicked "No Match": the request did not change and the rows shown stayed the same |
| screen | sort | Sortable column: lineNumber | not working | no visible control "lineNumber" on /part-resolution/RFQ-2026-04817 |
| screen | sort | Sortable column: requestedPartNumber | not working | no visible control "requestedPartNumber" on /part-resolution/RFQ-2026-04817 |
| screen | sort | Sortable column: quotedPartNumber | not working | no visible control "quotedPartNumber" on /part-resolution/RFQ-2026-04817 |
| screen | sort | Sortable column: matchStatus | not working | no visible control "matchStatus" on /part-resolution/RFQ-2026-04817 |
| screen | sort | Sortable column: receivedAt | not working | no visible control "receivedAt" on /analyst-queue |
| screen | sort | Sortable column: customerName | not working | no visible control "customerName" on /analyst-queue |
| screen | filter | Filter reviewStatus: Needs Review | not working | "Needs Review" is shown first (clicking it again changes nothing); after "Confirmed", clicked "Needs Review": the request did not change and the rows shown stayed the same |
| screen | filter | Filter reviewStatus: Confirmed | not working | "Confirmed" is shown first (clicking it again changes nothing); after "Needs Review", clicked "Confirmed": the request did not change and the rows shown stayed the same |
| screen | sort | Sortable column: lineNumber | not working | no visible control "lineNumber" on /extracted-lines/RFQ-2026-04817 |
| backend | filter:classification | filter:classification GET /api/v1/rfqs | not checkable | every record already shows "RFQ", so the filter cannot be told |
| backend | page | page GET /api/v1/rfqs/aog-pending | not checkable | fewer than 2 records, so paging cannot be told |
| backend | sort | sort GET /api/v1/rfqs/aog-pending | not checkable | no field the records differ on, so the order cannot be told |
| screen | sort | Sortable column: status | not checkable | clicked "status": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=status&sortOrder=desc&status=Pending, but the server answered the same rows (see the V-Backend list check) |
| screen | page | Pagination: server-side, 10 per page | not checkable | one page of records (Next has no next page) |
| screen | page | Pagination: client-side, 10 per page | not checkable | one page of records (Next has no next page) |
| screen | page | Pagination: server-side, 25 per page | not checkable | one page of records (Next has no next page) |
| backend | list | list GET /api/v1/rfqs | working |  |
| backend | search | search GET /api/v1/rfqs | working |  |
| backend | page | page GET /api/v1/rfqs | working |  |
| backend | sort | sort GET /api/v1/rfqs | working |  |
| backend | filter:priority | filter:priority GET /api/v1/rfqs | working |  |
| backend | create | create POST /api/v1/rfqs | working |  |
| backend | list | list GET /api/v1/discount-approvals | working |  |
| backend | search | search GET /api/v1/discount-approvals | working |  |
| backend | page | page GET /api/v1/discount-approvals | working |  |
| backend | sort | sort GET /api/v1/discount-approvals | working |  |
| backend | filter:status | filter:status GET /api/v1/discount-approvals | working |  |
| backend | filter:rfqId | filter:rfqId GET /api/v1/discount-approvals | working |  |
| backend | filter:lineId | filter:lineId GET /api/v1/discount-approvals | working |  |
| screen | nav | Discount Approvals -> Back to Availability & Pricing -> Availability and Pricing | working | opened /availability-pricing/RFQ-2026-04817 first; clicked "Back to Availability & Pricing" on /discount-approvals -> /availability-pricing/RFQ-2026-04817 (expected /availability-pricing/{rfqId}) |
| screen | load | On Load > Page > Discount Approvals -> GET /api/v1/discount-approvals | working | GET /api/v1/discount-approvals called |
| screen | error | Failure: Show the message 'Unable to load discount approvals. Please try again.' Keep the current filter and sort selections. Log the error and show a Retry button. | working | Retry calls the API again |
| screen | filter | Filter status: Pending | working | "Pending" is shown first (clicking it again changes nothing); after "Approved", clicked "Pending": no new request (done on the screen); the rows shown changed (1 -> 7 rows) |
| screen | filter | Filter status: Approved | working | clicked "Approved": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=requestedAt&sortOrder=asc&status=Approved; the rows shown changed (7 -> 1 rows) |
| screen | filter | Filter status: Rejected | working | clicked "Rejected": request now /api/v1/discount-approvals?page=1&pageSize=10&sortBy=requestedAt&sortOrder=asc&status=Rejected; the rows shown changed (7 -> 1 rows) |
| screen | load | On Load > Page > Discount Approvals -> GET /api/v1/users/me/permissions | working | GET /api/v1/users/me/permissions called |
| screen | load | On Load > Page > Discount Approvals -> GET /api/v1/discount-approvals/summary | working | GET /api/v1/discount-approvals/summary called |
| screen | load | On Load > Page > Part Resolution -> GET /api/v1/rfqs/{rfqId}/part-resolution | working | GET /api/v1/rfqs/{rfqId}/part-resolution called |
| screen | load | On Load > Page > Part Resolution -> GET /api/v1/rfqs/{rfqId}/part-resolution/summary | working | GET /api/v1/rfqs/{rfqId}/part-resolution/summary called |
| screen | load | On Load > Page > RFQ Detail -> GET /api/v1/rfqs/{rfqId}/aog-timer | working | GET /api/v1/rfqs/{rfqId}/aog-timer called |
| screen | action | Click > Acknowledge AOG -> POST /api/v1/rfqs/{rfqId}/aog-acknowledgement | working | POST /api/v1/rfqs/RFQ-2026-04817/aog-acknowledgement sent |
| screen | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs | working | GET /api/v1/rfqs called |
| screen | filter | Filter classification: RFQ | working | "RFQ" is shown first (clicking it again changes nothing); after "Follow-up", clicked "RFQ": no new request (done on the screen); the rows shown changed (3 -> 4 rows) |
| screen | filter | Filter classification: Follow-up | working | clicked "Follow-up": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=desc&classification=Follow-up; the rows shown changed (4 -> 3 rows) |
| screen | filter | Filter classification: Non-RFQ | working | clicked "Non-RFQ": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=desc&classification=Non-RFQ; the rows shown changed (4 -> 2 rows) |
| screen | sort | Sortable column: priority | working | clicked "priority": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=priority&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| screen | sort | Sortable column: channel | working | clicked "channel": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=channel&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| screen | sort | Sortable column: status | working | clicked "status": request now /api/v1/rfqs?page=1&pageSize=25&sortBy=status&sortOrder=asc&classification=RFQ; the order shown changed (4 -> 4 rows) |
| screen | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs/summary | working | GET /api/v1/rfqs/summary called |
| screen | load | On Load > Page > Analyst Queue -> GET /api/v1/rfqs/aog-pending | working | GET /api/v1/rfqs/aog-pending called |
| screen | load | On Load > Page > Extracted Lines -> GET /api/v1/rfqs/{rfqId}/lines | working | GET /api/v1/rfqs/{rfqId}/lines called |
