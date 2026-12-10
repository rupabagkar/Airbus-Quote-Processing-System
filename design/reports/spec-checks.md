# Spec checks

What the story asks and what the design shows, joined: 10 screen(s), 4 list(s), 3 action(s), 11 link(s).

## Story and design disagree (3)

- `lists/analyst-queue-table` sortable columns: the story says priority, receivedAt, customerName, channel, status, the design shows priority, customerName, receivedAt, status
- `lists/availability-and-pricing-table` sortable columns: the story says lineNumber, quotedPartNumber, warehouse, conditionCode, availableQuantity, leadTimeDays, unitPrice, the design shows lineNumber, quotedPartNumber, warehouse, conditionCode, availableQuantity, leadTimeDays
- `lists/discount-approvals-table` sortable columns: the story says requestedAt, customerName, discountPercent, contractDiscountPercent, status, the design shows customerName, contractDiscountPercent, requestedAt, status

## One has what the other lacks (14)

- `screens/edit-line` the design has the screen "03 · Edit Line", which the story does not name
- `screens/alternates-panel` the design has the screen "04 · Alternates Panel", which the story does not name
- `lists/analyst-queue-table` the design shows the column "ACK timer", which no field of get-analyst-queue fills
- `lists/analyst-queue-table` the story's filter "classification" is not in the design
- `lists/analyst-queue-table` the story searches this list, but the design shows no search box
- `lists/extracted-lines-table` the story's filter "reviewStatus" is not in the design
- `lists/extracted-lines-table` the design shows paging the story does not describe
- `lists/availability-and-pricing-table` the design shows the column "Description", which no field of get-availability-and-pricing fills
- `lists/availability-and-pricing-table` the design shows the column "Unit Price (EUR)", which no field of get-availability-and-pricing fills
- `lists/discount-approvals-table` the design shows the column "Requested Discount %", which no field of get-discount-approvals fills
- `lists/discount-approvals-table` the story's filter "status" is not in the design
- `actions/rfq-detail-acknowledge-aog` the story's action "Acknowledge AOG" is not a control in the design of its screen
- `actions/extracted-lines-save-line` the story's action "Save Line" is not a control in the design of its screen
- `actions/availability-pricing-release-lines-for-quoting` the story's action "Release Lines for Quoting" is not a control in the design of its screen

## Notes (26)

- `lists/analyst-queue-table` the field "subject" is in the story's list but the design shows no column for it
- `lists/analyst-queue-table` the field "aogIndicator" is in the story's list but the design shows no column for it
- `lists/analyst-queue-table` the field "channel" is in the story's list but the design shows no column for it
- `lists/availability-and-pricing-table` the field "contractReference" is in the story's list but the design shows no column for it
- `lists/discount-approvals-table` the field "discountPercent" is in the story's list but the design shows no column for it
- `screens/analyst-queue` the design control "Mailbox" has no behaviour in the story
- `screens/analyst-queue` the design control "CustomerPortal" has no behaviour in the story
- `screens/analyst-queue` the design control "MS" has no behaviour in the story
- `screens/rfq-detail` the design control "MS" has no behaviour in the story
- `screens/extracted-lines` the design control "MS" has no behaviour in the story
- `screens/part-resolution` the design control "Filter Element, Hydraulic" has no behaviour in the story
- `screens/part-resolution` the design control "MS" has no behaviour in the story
- `screens/availability-pricing` the design control "Hydraulic filter element" has no behaviour in the story
- `screens/availability-pricing` the design control "MS" has no behaviour in the story
- `screens/discount-approvals` the design control "MS" has no behaviour in the story
- `screens/decision` the design control "Reject" has no behaviour in the story
- `navigation/design-analyst-queue-to-discount-approvals` added the design's link "Discount Approvals" from analyst-queue to discount-approvals, which the story does not name
- `navigation/design-rfq-detail-to-analyst-queue` added the design's link "Analyst Queue" from rfq-detail to analyst-queue, which the story does not name
- `navigation/design-rfq-detail-to-discount-approvals` added the design's link "Discount Approvals" from rfq-detail to discount-approvals, which the story does not name
- `navigation/design-extracted-lines-to-analyst-queue` added the design's link "Analyst Queue" from extracted-lines to analyst-queue, which the story does not name
- `navigation/design-extracted-lines-to-discount-approvals` added the design's link "Discount Approvals" from extracted-lines to discount-approvals, which the story does not name
- `navigation/design-part-resolution-to-analyst-queue` added the design's link "Analyst Queue" from part-resolution to analyst-queue, which the story does not name
- `navigation/design-part-resolution-to-discount-approvals` added the design's link "Discount Approvals" from part-resolution to discount-approvals, which the story does not name
- `navigation/design-availability-pricing-to-analyst-queue` added the design's link "Analyst Queue" from availability-pricing to analyst-queue, which the story does not name
- `navigation/design-availability-pricing-to-discount-approvals` added the design's link "Discount Approvals" from availability-pricing to discount-approvals, which the story does not name
- `navigation/design-discount-approvals-to-analyst-queue` added the design's link "Analyst Queue" from discount-approvals to analyst-queue, which the story does not name

## Questions (62)

- Which screen shows the list "Alternates Panel" (GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "Summary chips" (GET /api/v1/discount-approvals/summary)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "Resolved Lines Table" (GET /api/v1/rfqs/{rfqId}/part-resolution)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "Match summary" (GET /api/v1/rfqs/{rfqId}/part-resolution/summary)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "AOG Timer Banner" (GET /api/v1/rfqs/{rfqId}/aog-timer)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "KPIs" (GET /api/v1/rfqs/summary)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which screen shows the list "AOG cards" (GET /api/v1/rfqs/aog-pending)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- On which screen is the "View Alternates" control (GET /api/v1/rfqs/{rfqId}/lines/{lineId}/alternates)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- On which screen is the "Approve" control (POST /api/v1/discount-approvals/{approvalId}/decision)? (Availability & Pricing / Decision / RFQ Detail / Discount Approvals / Extracted Lines / Analyst Queue / Part Resolution / RFQ Detail with the card's rfqId)
- Which record does "Extracted Lines" show: where does "rfqId" of GET /api/v1/rfqs/{rfqId}/lines come from?
- Which record does "Availability & Pricing" show: where does "rfqId" of GET /api/v1/rfqs/{rfqId}/availability-pricing come from?
- The design shows a table (Line, Requested Part No., Quoted Part No., Description, Qty, Match Status, Actions) on "Part Resolution". Which API fills it? (get-fleet-approved-alternates / get-discount-approvals / get-my-permissions / get-discount-approval-summary / get-resolved-rfq-lines / get-part-resolution-summary / get-aog-timer / get-analyst-queue / get-analyst-queue-summary / get-unacknowledged-aog-requests / get-extracted-rfq-lines / get-availability-and-pricing / get-rfq-detail)
- "Open RFQ" on "01 · Analyst Queue" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- What does the field showing "Search customer, subject or RFQ ID" on "01 · Analyst Queue" do? The design shows no button or list it belongs to.
- "Search customer, subject or RFQ ID" on "01 · Analyst Queue" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Clear filters" on "01 · Analyst Queue" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "02 · RFQ Detail" shows a table-like block without column headings ("Hello Satair team, we have an AOG on D-AIZQ (A320-214) at FR"). Is it a list of records, and what are its columns?
- "02 · RFQ Detail" shows a table-like block without column headings ("RFQ_D-AIZQ_parts.xlsx Excel · 24 KB Linked Open Purchase_req"). Is it a list of records, and what are its columns?
- "Extracted Lines" on "02 · RFQ Detail" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Acknowledge AOG" on "02 · RFQ Detail" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "10:14 received" on "02 · RFQ Detail" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "35% of the 15-minute window elapsed" on "02 · RFQ Detail" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "10:29 due" on "02 · RFQ Detail" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Copy" on "02 · RFQ Detail" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Open" on "02 · RFQ Detail" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Edit" on "03 · Extracted Lines" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Back to RFQ Detail" on "03 · Extracted Lines" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Part Resolution" on "03 · Extracted Lines" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Cancel" on "03 · Edit Line" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Save Line" on "03 · Edit Line" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "View Alternates" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "ABS0367-030" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Superseded" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "No Match" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Back to Extracted Lines" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Search part number or description" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Availability & Pricing" on "04 · Part Resolution" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Close" on "04 · Alternates Panel" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "View Discount Status" on "05 · Availability & Pricing" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Back" on "05 · Availability & Pricing" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Analyst Queue" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "RFQ-2026-04817" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Part Resolution" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Availability & Pricing" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "5 lines ready" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "·" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "1 line held" on "05 · Availability & Pricing" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Release 5 Lines for Quoting" on "05 · Availability & Pricing" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Review" on "06 · Discount Approvals" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Back to Availability & Pricing" on "06 · Discount Approvals" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Analyst Queue" on "06 · Discount Approvals" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "RFQ-2026-04817" on "06 · Discount Approvals" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Availability & Pricing" on "06 · Discount Approvals" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Where does the link "Discount Approvals" on "06 · Discount Approvals" lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Refresh" on "06 · Discount Approvals" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Dismiss" on "06 · Discount Approvals" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- What does the field showing "Add context for the analyst, e.g. matched competitor offer for AOG support" on "06 · Decision" do? The design shows no button or list it belongs to.
- "Cancel" on "06 · Decision" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- "Approve" on "06 · Decision" links to a frame that is not one of the screens. Where does it lead? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Which page opens the dialog "03 · Edit Line", and with which control? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Which page opens the dialog "04 · Alternates Panel", and with which control? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)
- Which page opens the dialog "06 · Decision", and with which control? (01 · Analyst Queue / 02 · RFQ Detail / 03 · Extracted Lines / 04 · Part Resolution / 05 · Availability & Pricing / 06 · Discount Approvals)

