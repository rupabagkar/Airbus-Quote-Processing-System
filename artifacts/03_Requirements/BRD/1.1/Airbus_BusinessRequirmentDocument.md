# BUSINESS REQUIREMENTS DOCUMENT (BRD)
## Airbus Quote Procesing System
**Initiative:** Satair RFQ Quote Automation - Intake, Part Resolution, Availability and Pricing | **Version:** 0.1 | **Status:** Draft - Discovery | **Date:** 10/12/2026

=============================================================================
1. DOCUMENT CONTROL
=============================================================================
- Document Owner: Product Manager
- Business Sponsor: Business Sponsor
- Compliance Reviewer: Chief Compliance Officer
- Tech Lead: Technology Lead
- Classification: Confidential
- AI Confidence Score: 95%
- Quality Standard: URGENT Principle (Understandable, Redundant-free, Grounded, Easily tested, Necessary, Traceable)

=============================================================================
2. EXECUTIVE SUMMARY
=============================================================================
Overview pending discussion...



=============================================================================
3. BUSINESS CONTEXT & PROBLEM STATEMENT
=============================================================================
Current State (AS-IS):
Quote analysts manually read each RFQ, look up parts, stock and prices, and type quotes by hand. AOG requests wait in the same queue as routine RFQs.

Problem Statements:
• [Throughput] Manual reading and quote typing limits analyst capacity.
• [AOG prioritisation] AOG requests are not separated from routine RFQs, risking delayed response to grounded aircraft.

Future State (TO-BE):
RFQs are ingested automatically from mailbox and portal, lines extracted with confidence scores, AOG prioritised with a 15-minute timer, parts resolved against the catalogue including supersessions and fleet-approved alternates, and stock and contract or list pricing applied, with over-contract discounts held for Sales Manager approval.


=============================================================================
4. STRATEGIC OBJECTIVES & SUCCESS METRICS
=============================================================================
• [OBJ-01] Reduce manual quote effort and prioritise AOG RFQs

Success Metrics:


=============================================================================
5. SCOPE DEFINITION (MVP)
=============================================================================
In-Scope Epics:
• [E1] RFQ Intake: Mailbox and portal intake, extraction with confidence, AOG priority with 15-minute timer
• [E2] Part Resolution: Catalogue match, supersession, fleet-approved alternates
• [E3] Availability and Pricing: Stock by warehouse, condition code, lead time; contract or list price; discount approval

Out of Scope:
• Second half of quote flow (quote dispatch, order conversion) - assumed out of scope for this project, to be confirmed
• Second half of quote flow (quote dispatch onwards) - stated as later phase

Key Assumptions:
• AS-01 ★ AI-Added: This project covers only the first half of the quote flow; quote sending and order conversion are a later phase.
• AS-01: Quote Analyst works in a web browser (★ AI-Added)

=============================================================================
6. STAKEHOLDERS, RACI MATRIX & USER PERSONAS
=============================================================================
RACI Matrix:


User Personas:
• Role: Reviews low-confidence extractions and prepares quotes
  - Goals: –
  - Pain Points: –
  - Permissions: web

• Role: Approves discounts beyond contract
  - Goals: –
  - Pain Points: –
  - Permissions: –

• Role: Reviews agent decision logs
  - Goals: –
  - Pain Points: –
  - Permissions: –

=============================================================================
7. FUNCTIONAL REQUIREMENTS (URGENT COMPLIANT)
=============================================================================
[FR-001] The intake agent shall route any extraction scoring below 85% confidence to a Quote Analyst for review so that inaccurate quotes are not produced.
  - Acceptance Criteria: Given an extracted RFQ item with confidence 84%, When extraction completes, Then the item appears in the RFQ Inbox flagged for analyst review
  - Source: User @ turn 3
  - URGENT Alignment: 10/12 — weak on U, T

[FR-002] The system shall log every agent decision with timestamp, input, output and confidence so that auditors can reconstruct how each quote was produced.
  - Acceptance Criteria: Given an agent matches a superseded part, When the match is applied, Then a log entry records the original part, replacement, rule and timestamp
  - Source: User @ turn 3
  - URGENT Alignment: 10/12 — weak on G, T

=============================================================================
8. NON-FUNCTIONAL REQUIREMENTS (NFRs)
=============================================================================
[NFR-001] (performance) AOG RFQs shall be prioritised and surfaced within the AOG timer
  - Metric / SLA: 15 minutes
  - Source: Project context

=============================================================================
9. BUSINESS RULES & DATA REQUIREMENTS
=============================================================================
Business Rules:


Core Data Entities:


=============================================================================
10. INTEGRATION REQUIREMENTS
=============================================================================


=============================================================================
11. RISKS & MITIGATION STRATEGIES
=============================================================================
• [RSK-01] Export control and airworthiness traceability for parts may apply; counsel must confirm (Prob: medium, Impact: high)
  - Mitigation: Raise with compliance reviewer

=============================================================================
12. OPEN QUESTIONS & DEFERRED DECISIONS
=============================================================================
• [OQ-01] Is the 85% threshold per line, per RFQ or per field? (Options: –, Owner: Business owner (unnamed), Due: Sprint 1)
• [OQ-02] What is the audit log retention period and is immutability required? (Options: –, Owner: Compliance reviewer (unnamed), Due: Sprint 1)
• [OQ-03] Who is speaking, and what is their role? (Options: –, Owner: User, Due: Sprint 1)

=============================================================================
13. REQUIREMENTS TRACEABILITY MATRIX (RTM)
=============================================================================


=============================================================================
14. DOCUMENT SIGN-OFF
=============================================================================
• Business Sponsor: ____________________ Date: _________
• Product Manager: _____________________ Date: _________
• Compliance Officer: __________________ Date: _________
• Technology Lead: _____________________ Date: _________
