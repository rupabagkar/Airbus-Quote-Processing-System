# Gate Decisions

This document explains every validation gate decision and any policy overrides applied.

## ✔ V0-Scaffold: P0: Scaffold Validation (install/build/run the bare scaffold)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 64927ms
- **Policy version:** applied

### Checks

- ✔ Scaffolded project exists — Resolved via explicit: configured project directory (frontendRoot: c:\Users\a823496\Documents\Demo\Airbus-Working\Airbus-Quote-Processing-System\airbus-quote-processing-system-frontend) | scaffold bootstrap: ran=true, action="reused", frontendFramework="react", frontendRoot="c:\Users\a823496\Documents\Demo\Airbus-Working\Airbus-Quote-Processing-System\airbus-quote-processing-system-frontend", expectedFiles=[package.json, vite.config.ts, tsconfig.json, index.html, src/main.tsx, src/App.tsx, src/index.css]
- ✔ Scaffold matches configured frontendFramework — frontendFramework=react matches the on-disk scaffold
- ✖ Angular app build excludes test-only setup files — Not an Angular project
- ✖ Angular Tailwind/PostCSS content matches declared dependencies — Not an Angular project
- ✔ Frontend: npm install succeeds
- ✔ Frontend: npm run build succeeds
- ✔ Frontend: npm run dev starts and becomes ready — Ready at http://localhost:5173
- ✔ Backend: Maven build succeeds
- ✔ Backend: server starts without crashing — 2026-12-10T21:42:35.763+05:30  INFO 4808 --- [airbus-quote-processing-system-backend] [           main] o.s.boot.tomcat.TomcatWebServer          : Tomcat started on port 3000 (http) with context path '/'

## ✔ V1: Design Structural (empty screens = hard block)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 175ms
- **Policy version:** applied

### Checks

- ✔ design.ir.json is valid JSON
- ⚠ design.ir.json schema: 30 non-critical warning(s) — $.components[0].type: Value "ui" not in enum [atom, molecule, organism, template, page]; $.components[1].type: Value "ui" not in enum [atom, molecule, organism, template, page]; $.components[2].type: Value "ui" not in enum [atom, molecule, organism, template, page]; $.components[3].type: Value "ui" not in enum [atom, molecule, organism, template, page]; $.components[4].type: Value "ui" not in enum [atom, molecule, organism, template, page]
- ✔ IR has design tokens field
- ✔ IR has "meta" field
- ✔ IR has "screens" field
- ✔ IR has "components" field
- ✔ IR has "navigation" field
- ✔ IR has "apiContracts" field
- ✔ Design IR has 9 screen(s)
- ✔ No dangling component references
- ✔ All screens have route paths
- ✔ All tokens are well-formed
- ✔ No critical a11y issues

## ✔ V1.2: Hierarchy Quality (confidence > 75%)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 135ms
- **Policy version:** applied

### Checks

- ✔ IR enhanced with hierarchy data — IR version: 2.0
- ✔ All 9 screen(s) enhanced with hierarchy
- ✔ Hierarchy confidence: 89.9% — Min: 89.9%, Avg: 89.9%
- ✔ No hierarchy errors detected
- ⚠ 1375 hierarchy warning(s) — Orphan nodes or overlapping siblings detected

## ✔ V2-API: API Boundary

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 227ms
- **Policy version:** applied

### Checks

- ✔ API manifest is valid JSON
- ✔ API covers all Design IR contracts
- ✔ Auth annotations present

## ✔ V-Backend: Backend Contract (advisory — starts the generated server, calls every endpoint)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 21502ms
- **Policy version:** applied

### Checks

- ✔ Generated backend starts and listens — c:\Users\a823496\Documents\Demo\Airbus-Working\Airbus-Quote-Processing-System\airbus-quote-processing-system-backend
- ✔ Every documented endpoint answers without crashing — 18/18 ok
- ⚠ The story's flows answer in the story's shapes, and its lists page, sort and filter — 13/15 ok (0/2 call(s) repaired by the LLM) — get GET /api/v1/rfqs/{rfqId}: it lacks senderEmail, body, readableAttachments, attachments | list GET /api/v1/rfqs/aog-pending: its rows lack partNumber, remainingSeconds

## ✔ V2-UI: UI Boundary

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 8ms
- **Policy version:** applied

### Checks

- ✔ Manifest is valid JSON
- ✔ All manifest files exist on disk
- ✔ UI architecture plan was produced
- ✔ UI build plan was produced
- ✔ TypeScript types file generated
- ✔ No forbidden security patterns in generated code
- ✔ UI builder confidence above minimum threshold — Confidence: 79.5%
- ✖ Angular Tailwind/PostCSS content matches declared dependencies — Not an Angular project

## ✔ V-Fresh: Fresh Workspace Validation (cache-hit runs made visible, not silent)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 110ms
- **Policy version:** applied

### Checks

- ✔ Run freshness classification — fresh

## ✔ V3: Security (BLOCKING on critical findings)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 3ms
- **Policy version:** applied

### Checks

- ✔ Security report is valid JSON
- ✔ OWASP Top 10 compliance profile — OWASP Top 10 (2021) applied — policies: owasp
- ✔ Security finding severity summary — critical=0, high=0, medium=3, low=0, info=0
- ✔ No critical security findings
- ✔ SecurityAuditor agent completed successfully

## ✔ V5-Repair: Quality: Screen Repair

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2ms
- **Policy version:** applied

### Checks

- ✖ Screen repair ran — ScreenRepairAgent did not run in this pipeline (no ScreenRepairAgent-report.json) — no post-generation structural repair was applied

## ✔ V8: Compile Check (tsc) — PRODUCTION ENFORCED: blocks on TypeScript errors

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 7015ms
- **Policy version:** applied

### Checks

- ✔ tsconfig.json exists — Found
- ✔ TypeScript compilation — No compile errors
- ✔ Import resolution — All imports resolve

## ✔ V-Standards: Code Standards (advisory — runs the projects' own linters)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 9443ms
- **Policy version:** applied

### Checks

- ⚠ frontend lint runs — no lint script in package.json
- ✔ backend code passes its linter — javac -Xlint: 0 error(s), 0 warning(s)

## ✔ V4: Quality

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2ms
- **Policy version:** applied

### Checks

- ✔ Test report is valid JSON
- ✔ TestingAgent completed successfully
- ✔ Test files were generated — 13 test artifact(s)
- ⚠ Code coverage / test-execution policy (controlled-testing mode) — Coverage below threshold (need statements>=90%, branches>=80%, functions>=90%, lines>=90%; got statements=32.58%, branches=31.07%, functions=23.84%, lines=33.69%) — warning only (controlled-testing mode).
- ✔ All tests passed — 177/177 passed in 0ms

## ⚠ V-Trace: Rule Trace (advisory — the story plan's stated texts and endpoints in the generated code)

- **Result:** Failed
- **Blocking:** No
- **Duration:** 658ms
- **Policy version:** applied

### Checks

- ✖ Story texts and endpoints traced in the generated code — texts 0/0, endpoints 18/18 (0 no screen calls), 0 control(s) the story names not connected, 83 design control(s) the story gives no behaviour, 5 page(s) nothing links to, 0 traced but no generated test exercises it (design/reports/rule-trace.json)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "arrow-right" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "flag" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Availability &amp; Pricing" (pages/AlternatesPanelPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Mailbox" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "CustomerPortal" (pages/AnalystQueuePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Hydraulic filter element" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "5 lines ready" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "·" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "1 line held" (pages/AvailabilityPricingPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Contract discount" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "arrow-right" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Requested discount" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Dismiss" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Review" (pages/DecisionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Dismiss" (pages/DiscountApprovalsPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Part Resolution" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "alert" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "1" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "2" (pages/EditLinePage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "alert" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "1" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "2" (pages/ExtractedLinesPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "flag" (pages/PartResolutionPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Customers" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Reports" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Settings" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Updated 09 Dec 2026, 09:42 UTC" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "bell" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "MS" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "more-horizontal" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "Due 09 Dec 2026, 10:29 CET" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "10:14 received" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "35% of the 15-minute window elapsed" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "10:29 due" (pages/RfqDetailPage.tsx)
- ⚠ A design control the story gives no behaviour (its notice says it is not connected yet) — "alert" (pages/RfqDetailPage.tsx)
- ✖ A page no route or link reaches — /rfq-detail/:rfqId (pages/routes.tsx)
- ✖ A page no route or link reaches — /extracted-lines/:rfqId (pages/routes.tsx)
- ✖ A page no route or link reaches — /part-resolution/:rfqId (pages/routes.tsx)
- ✖ A page no route or link reaches — /availability-pricing/:rfqId (pages/routes.tsx)
- ✖ A page no route or link reaches — /decision/:approvalId (pages/routes.tsx)

## ✔ V7: Quality: Navigation Graph

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2ms
- **Policy version:** applied

### Checks

- ✔ Navigation graph report is valid JSON
- ✔ All IR routes present in generated routes file
- ✔ All IR screens have a route defined
- ✔ Dead-end screen check
- ✔ No dangling navigation edges
- ✔ All screens are reachable
- ✔ All code routes documented in IR
- ✔ Accepted story navigation has an executable trigger
- ✔ Navigation graph overall result — 0 failure(s), 0 warning(s), 0 info

## ✔ V5-Visual: Quality: Visual Fidelity

- **Result:** Passed
- **Blocking:** No
- **Duration:** 3ms
- **Policy version:** applied

### Checks

- ✔ Report is valid JSON
- ⚠ Some screens below fidelity threshold — 4 screen(s) below threshold — avg fidelity 93.2%
- ✔ No severely broken screens
- ✖ Every screen's fidelity ≥ 99% (pass mark) — 4 screen(s) below 99%: 01 · Analyst Queue 94.0%, 03 · Edit Line 96.4%, 04 · Alternates Panel 96.2%, 06 · Discount Approvals 86.3%
- ✔ Average fidelity score above floor (5%) — screens rendered at all
- ✔ No screen has a critical structural fidelity failure (sibling overlap, extraneous off-route content, unexpected vertical expansion)

## ✔ V6: Confidence Audit

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2ms
- **Policy version:** applied

### Checks

- ✔ Confidence audit report is valid JSON
- ⚠ Confidence audit overall result — 0/0 items passed, 0 partial, 0 failed
- ✔ Human-readable confidence report produced — design/reports/confidence-audit.md

## ✔ V9: Dependencies Installed (PRODUCTION ENFORCED: blocks on npm install failure)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 3ms
- **Policy version:** applied

### Checks

- ✔ DependencyInstaller report is valid JSON
- ✔ npm install completed successfully — 311 packages installed
- ✔ node_modules directory exists
- ✔ Critical dependencies installed (6 verified)
- ✔ Dependency conflicts resolved (2 detected) — 2 conflict(s) detected and 3 fix(es) applied
- ✔ Dependency Installation Summary — All dependencies installed successfully (311 packages, 2 conflict(s) handled)

## ✔ V10-CSS: CSS Validation (PostCSS/Tailwind — production build, not just tsc)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 2732ms
- **Policy version:** applied

### Checks

- ✔ Generated project target resolved — c:\Users\a823496\Documents\Demo\Airbus-Working\Airbus-Quote-Processing-System\airbus-quote-processing-system-frontend (via explicit: configured project directory)
- ✔ No CSS/PostCSS syntax errors

## ✔ V11-Build: Build Validation (npm run build must succeed)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 3945ms
- **Policy version:** applied

### Checks

- ✔ package.json has a "build" script
- ✔ npm run build succeeds

## ✔ V12-Startup: Runtime Startup Validation (npm run dev must boot and serve 200s)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 5981ms
- **Policy version:** applied

### Checks

- ✔ Dev server becomes ready and accepts connections — Ready at http://localhost:5173
- ✔ All 7 checked endpoint(s) respond with HTTP 200 — /, /src/main.tsx, /src/index.css, /src/App.tsx, /src/styles/tokens.css, /src/styles/toast.css, /src/pages/routes.tsx

## ✔ V13-Routes: Route Availability (every current screen must have a working route)

- **Result:** Passed
- **Blocking:** Yes
- **Duration:** 322ms
- **Policy version:** applied

### Checks

- ✔ Routes file exists — src\pages\routes.tsx
- ✔ Every design screen has a corresponding route — 9 screen(s) all routed
- ✔ No stale routes detected

## ✔ V14-Freshness: Generated Output Freshness (advisory — flags output that predates a since-landed generator fix)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 185ms
- **Policy version:** applied

### Checks

- ⚠ Deployed generated files located for comparison — No on-disk generated files matched any screen — freshness check skipped (see route-completeness gate for missing-file findings)
- ⚠ Atom-component files carry a generator fingerprint — 39 atom-component file(s) predate the fingerprint mechanism itself — freshness genuinely UNKNOWN for these, not assumed fresh: src\components\AppShellSatairQuoteDeskSidebar.test.tsx, src\components\AppShellSatairQuoteDeskSidebarHeader.test.tsx, src\components\ErrorBoundary.tsx, src\components\FileUpload.tsx, src\components\HoverAcknowledgeAog.test.tsx, src\components\HoverActionBar.test.tsx, src\components\HoverColumn.test.tsx, src\components\HoverNoMatchChip.test.tsx, src\components\HoverOpen.test.tsx, src\components\HoverRow.test.tsx, src\components\HoverSegmentFollowUp.test.tsx, src\components\HoverSegmentNeedsReview.test.tsx, src\components\HoverSegmentNonRfq.test.tsx, src\components\IconChevronDown.test.tsx, src\components\IconChevronRight.test.tsx, src\components\IconClock.test.tsx, src\components\IconFallbacks.tsx, src\components\IconFile.test.tsx, src\components\IconInfo.test.tsx, src\components\IconList.test.tsx, src\components\IconMail.test.tsx, src\components\IconRefresh.test.tsx, src\components\IconSearch.test.tsx, src\components\IconTag.test.tsx, src\components\index.ts, src\components\PillEarlier.test.tsx, src\components\Screen01AnalystQueue.test.tsx, src\components\Screen02RfqDetail.test.tsx, src\components\Screen03EditLine.test.tsx, src\components\Screen03ExtractedLines.test.tsx, src\components\Screen04PartResolution.test.tsx, src\components\Screen05AvailabilityPricing.test.tsx, src\components\Screen06Decision.test.tsx, src\components\Screen06DiscountApprovals.test.tsx, src\components\SEO.tsx, src\components\Spinner.tsx, src\components\ThemeProvider.tsx, src\components\ThemeToggle.tsx, src\components\types.ts
- ✔ Atom-component files reflect the current generator — 30/69 atom-component file(s) verified fresh

## ⚠ V15-LiveDomGeometry: Live DOM Geometry (first-class — real-browser overlap/clipping/hidden-control/region-collision/height-mismatch/detached-region/overflow checks)

- **Result:** Failed
- **Blocking:** No
- **Duration:** 8985ms
- **Policy version:** applied

### Checks

- ✖ No blocking live-DOM geometry findings (sibling overlap, interactive obstruction, hidden interactive control, region collision, page-level overflow) — 6 blocking finding(s) across 9 route(s): hidden-interactive-control@/analyst-queue, hidden-interactive-control@/rfq-detail, hidden-interactive-control@/extracted-lines, hidden-interactive-control@/part-resolution, hidden-interactive-control@/availability-pricing

## ✔ V16-RelativeGeometry: Relative Geometry Fidelity (advisory — per-node Figma-vs-rendered position/size/overlap drift)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 5607ms
- **Policy version:** applied

### Checks

- ✔ No blocking relative-geometry findings (position/size/overlap drift between Figma and the rendered DOM) — 9 screen(s) scanned, 0 blocking findings

## ✔ V17-MacroLayout: Macro Layout (advisory — page-level region ownership/orientation/composition checks)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 4166ms
- **Policy version:** applied

### Checks

- ⚠ No blocking macro layout composition findings (page-level region ownership/orientation) — 9 route(s) with composition findings: /analyst-queue, /rfq-detail, /extracted-lines, /edit-line, /part-resolution

## ✔ V18-InteractiveComponentReadiness: Interactive Component Readiness (advisory — upload-trigger wiring, button clickability, radio/tab/label/table-cell semantics)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 105515ms
- **Policy version:** applied

### Checks

- ⚠ No failing interactive-component subsystem (fileUploadReadiness, buttonClickability, radioGroups, tabFilterChips, labelMisclassification, formControlContract, tableVisualCellIntegrity) — 2 subsystem(s) not passing: componentBusinessReadiness(fail), tableVisualCellIntegrity(fail)

## ✔ V19-RegionOwnershipDrift: Region Ownership Drift (advisory — declared region membership/order vs. rendered DOM, both frameworks)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 10532ms
- **Policy version:** applied

### Checks

- ⚠ No blocking region-ownership drift (MISSING_MEMBER/INTERLEAVED/SPLIT_ACROSS_PARENTS between declared regions and the rendered DOM) — 49 blocking finding(s) across 9 screen(s): MISSING_MEMBER@/rfq-detail, MISSING_MEMBER@/rfq-detail, MISSING_MEMBER@/rfq-detail, MISSING_MEMBER@/part-resolution, MISSING_MEMBER@/part-resolution

## ✔ V32-RegionOwnershipReconciliation: Region Ownership Reconciliation (advisory — drift findings classified and routed to generator vs. confirmed no-action-needed)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 5567ms
- **Policy version:** applied

### Checks

- ⚠ Region ownership drift findings classified and routed to their fix owner (generator vs. no-action-needed) — 50 finding(s) routed to the generator, 913 confirmed no-action-needed (calibration match) — by category: MISSING_MEMBER=49, ORDER_DRIFT=1

## ✔ V20-LayoutIntentDiagnostics: Layout Intent Diagnostics (advisory — no-scroll-owner-for-overflow / duplicate-scroll-owner build-time lint)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 368ms
- **Policy version:** applied

### Checks

- ⚠ No layout intent diagnostics (no-scroll-owner-for-overflow / duplicate-scroll-owner) — 30 diagnostic(s) across 9 screen(s): duplicate-scroll-owner@/analyst-queue, duplicate-scroll-owner@/analyst-queue, duplicate-scroll-owner@/analyst-queue, duplicate-scroll-owner@/rfq-detail, duplicate-scroll-owner@/rfq-detail

## ✔ V21-HierarchyOrderDrift: Hierarchy Order Drift (advisory — declared reading order/nesting vs. rendered DOM)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 5564ms
- **Policy version:** applied

### Checks

- ⚠ No blocking hierarchy order drift (DROPPED_NODE/ORDER_INVERSION between declared reading order and the rendered DOM) — 568 blocking finding(s) across 9 screen(s): DROPPED_NODE@/rfq-detail, DROPPED_NODE@/rfq-detail, DROPPED_NODE@/rfq-detail, DROPPED_NODE@/rfq-detail, DROPPED_NODE@/rfq-detail

## ✔ V22-SpacingFidelity: Spacing Fidelity (advisory — fully-collapsed gaps + partial drift vs. Figma-authored itemSpacing)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 5403ms
- **Policy version:** applied

### Checks

- ⚠ No blocking spacing drift (fully-collapsed gaps or partial drift beyond the driftPx:4/driftPct:0.10 tolerance) — 73 blocking finding(s) across 9 screen(s): SPACING_LOSS@/analyst-queue, SPACING_LOSS@/rfq-detail, SPACING_LOSS@/rfq-detail, SPACING_LOSS@/rfq-detail, SPACING_LOSS@/rfq-detail

## ✔ V23-ZoomStability: Zoom Stability (advisory — 80/90/100/110/125/150/175% zoom matrix: title/header center stability, region-escape-under-zoom, table/interaction/overflow checks)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 68175ms
- **Policy version:** applied

### Checks

- ⚠ No blocking findings (overflow/table/interaction/region-escape) across the 80/90/100/110/125/150/175% zoom matrix — 8 blocking finding(s) across 9 screen(s): element positioned outside parent bounds: element's right edge extends 45px beyond its own direct parent's right edge (75% of its own width), and the parent has no horizontal-scroll ownership (overflow-x: visible) (nodeId=135:575, parentNodeId=135:572)@/edit-line(834@100%), element positioned outside parent bounds: element's right edge extends 39px beyond its own direct parent's right edge (16% of its own width), and the parent has no horizontal-scroll ownership (overflow-x: visible) (nodeId=135:541, parentNodeId=135:540)@/edit-line(768@100%), element positioned outside parent bounds: element's right edge extends 53px beyond its own direct parent's right edge (88% of its own width), and the parent has no horizontal-scroll ownership (overflow-x: visible) (nodeId=135:575, parentNodeId=135:572)@/edit-line(768@100%), control BUTTON[I135:503;174:25655]: uncovered at canonical viewport, now covered by DIV[135:838]@/edit-line(390@100%), element positioned outside parent bounds: element's right edge extends 31px beyond its own direct parent's right edge (52% of its own width), and the parent has no horizontal-scroll ownership (overflow-x: visible) (nodeId=135:575, parentNodeId=135:572)@/edit-line(1440@150%)
- ⚠ Header/title horizontal center stays within tolerance of the canonical 1440@100% point across every zoom level — 6 unstable title(s): App header@/analyst-queue (shift 42px), Page header@/analyst-queue (shift 42px), Page header@/edit-line (shift 24px), Modal header@/edit-line (shift 154px), RFQ header@/alternates-panel (shift 24px)

## ✔ V24-ProjectCorpusRegression: Project Corpus Regression (advisory, OPT-IN via thresholds.enabled=true — 5-project dashboard/table/form/nav/responsive-heavy regression fence; off by default, expensive)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 1ms
- **Policy version:** applied

### Checks

- ⚠ 5-project category-diverse corpus regression suite (dashboard/table/form/nav/responsive-heavy) — Skipped — set thresholds.enabled=true to run (expensive: 5 full project regressions, unrelated to this project)

## ✔ V25-LayoutOwnership: Layout Ownership (advisory — declared-vs-actual DOM ownership: parent-under-reserves, overlay-in-flow, expanded-content-under-measured, flow-chain-break, duplicate scroll ownership, width/height collapse)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 8058ms
- **Policy version:** applied

### Checks

- ⚠ No declared-vs-actual layout ownership conflicts (parent-reserves-too-little, overlay-stuck-in-flow, duplicate scroll ownership, width/height collapse) — 18 finding(s) across 3 route(s): /analyst-queue, /edit-line, /alternates-panel

## ✔ V31-LayoutOwnershipRepair: Layout Ownership Repair (advisory — width-collapse/container-height-mismatch/flow-chain-break auto-corrected; overlay-in-flow/scroll-ownership-conflict reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 7399ms
- **Policy version:** applied

### Checks

- ⚠ Repaired findings no longer present on re-scan (/analyst-queue) — 3 finding(s) the repair targeted are still present after re-scan — fix may not have taken effect as expected
- ⚠ Repaired findings no longer present on re-scan (/alternates-panel) — 1 finding(s) the repair targeted are still present after re-scan — fix may not have taken effect as expected
- ⚠ High-confidence ownership conflicts (width-collapse, container-height-mismatch, flow-chain-break) auto-repaired; overlay-in-flow and scroll-ownership-conflict reported only — 6 edit(s) applied across 2 route(s) (6 auto-fixable, 12 report-only findings total)

## ✔ V26-ActiveScreenStateBoundary: Active Screen-State Boundary (advisory — extraneous off-route content, unexpected vertical expansion vs. Figma-authored frame height)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 4477ms
- **Policy version:** applied

### Checks

- ⚠ No extraneous (off-route) content and no unexpected vertical expansion vs. the Figma frame's own authored height — 5 route(s) with boundary findings: /rfq-detail, /extracted-lines, /part-resolution, /availability-pricing, /decision

## ✔ V27-AssetResolution: Image Asset Resolution (blocking — every generated page file is re-scanned and repaired post-generation regardless of which branch produced it; fails if a visible asset with a confirmed local file still ships unresolved, or a primary image asset is unresolved with no local file available)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 441ms
- **Policy version:** applied

### Checks

- ✔ asset-resolution-report.json generated — 128 page file(s) scanned, 269 image reference(s) found
- ✔ No visible asset with a matching real local file was left unresolved in the generated output
- ✔ No primary (non-icon, image-fill) visible asset is unresolved
- ✔ Every asset a generated page references is on disk

## ✔ V28-ContainerLeafCollapse: Container-vs-Leaf Flattening (blocking — a real multi-control container collapsed into a single flattened image, silently dropping its real interactive children)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 292ms
- **Policy version:** applied

### Checks

- ✔ container-leaf-collapse-report.json generated — 128 page file(s) scanned
- ✔ No multi-control container (2+ independent child controls) was collapsed into a single flattened image, silently dropping its real children

## ✔ V46-StructuralCompleteness: Structural Region Completeness (blocking — a required CARD_GRID/CARD/TABLE/FORM/TAB_LIST region present in Design IR vanishes entirely from every generated page file)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 481ms
- **Policy version:** applied

### Checks

- ✔ 40 required structural region(s) checked (CARD_GRID/CARD/TABLE/FORM/TAB_LIST)
- ✔ No required structural region (CARD_GRID/CARD/TABLE/FORM/TAB_LIST) present in Design IR is entirely absent from the generated output

## ✔ V47-InteractionAudit: Interaction Audit (advisory — AST-based onClick/role/tabIndex/aria-label wiring, dead-click/no-visible-feedback detection)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 789ms
- **Policy version:** applied

### Checks

- ⚠ No failing interaction-audit finding (dead icons/buttons, missing upload wiring, dead-click/no-visible-feedback controls, and 14 other structural checks) — 23 failing finding(s) across 9 screen(s): icon:Icon/alert@139:720, icon:Icon/alert@139:921, icon:Icon tile/alert@128:75, icon:Icon/alert@128:205, icon:Icon/alert@176:1043

## ✔ V29-IconFidelity: Icon Fidelity (advisory — icon rendered box vs. Figma-authored bounds, >5% divergence)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 7041ms
- **Policy version:** applied

### Checks

- ✔ No icon rendered at a natural-asset size diverging >5% from its Figma-authored bounds — 9 screen(s) scanned, 0 icon fidelity findings

## ✔ V30-ComponentPositionRepair: Component Position Repair (advisory — high-confidence Figma-vs-rendered drift auto-corrected; medium/low-confidence findings reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2554ms
- **Policy version:** applied

### Checks

- ⚠ High-confidence position/size drift auto-repaired; medium/low-confidence findings reported only — 0 edit(s) applied across 0 route(s) (confidence: 0 high, 35 medium, 22 low)

## ✔ V48-ContainerHeightRepair: Container Height Repair (advisory — high-confidence min-height mismatch auto-corrected via simulation-confirmed cross-axis-centering fix; medium/low-confidence findings reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2139ms
- **Policy version:** applied

### Checks

- ⚠ High-confidence min-height mismatch auto-repaired (simulation-confirmed net drift improvement, zero regressions); medium/low-confidence findings reported only — 0 edit(s) applied across 0 route(s) (confidence: 0 high, 5 medium, 30 low)

## ✔ V49-RepeatedRowHeightRepair: Repeated-Row Height Repair (advisory — high-confidence repeated-row cumulative drift auto-corrected; medium/low-confidence findings reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 2574ms
- **Policy version:** applied

### Checks

- ⚠ High-confidence repeated-row cumulative drift auto-repaired (simulation-confirmed net drift improvement, zero regressions); medium/low-confidence findings reported only — 0 edit(s) applied across 0 route(s) (confidence: 0 high, 6 medium, 40 low)

## ✔ V50-VisualFidelityRepair: Visual Fidelity Repair (advisory — button height, spacing, icon alignment, border/token fallback, and navigation/modal/dropdown/occlusion structural fixes auto-applied where a real, unambiguous defect was found)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 11561ms
- **Policy version:** applied

### Checks

- ⚠ Button height, spacing, icon alignment, border/token fallback, and navigation/modal/dropdown/occlusion structural repairs applied where a real, unambiguous defect was found — 0 edit(s) applied (none); 124 finding(s) left unrepaired

## ✔ V39-IconTextStackingDetector: Icon+Text Stacking Detector (advisory — Figma horizontal icon/label pairs rendered stacked)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 400ms
- **Policy version:** applied

### Checks

- ⚠ Icon+text stacking scan complete (detection only — no repair applied) — 0 stacking finding(s) + 5 alignment finding(s) across 4 screen(s)

## ✔ V40-RowVariantStructureDetector: Row-Variant Structure Mismatch Detector (advisory — repeated row/list-item fill, height, action-icon-side drift)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 400ms
- **Policy version:** applied

### Checks

- ⚠ Row-variant structure scan complete (detection only — no repair applied) — 2 real finding(s) across 1 screen(s)

## ✔ V51-IconTextStackingRepair: Icon+Text Stacking Repair (advisory — high-confidence flex-direction/items-center correction for a Figma horizontal icon/label pair rendered stacked; medium/low-confidence findings reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 278ms
- **Policy version:** applied

### Checks

- ⚠ High-confidence icon+text stacking auto-corrected (unambiguous flex-direction/items-center rewrite only); medium/low-confidence findings reported only — 0 edit(s) applied across 0 screen(s) (confidence: 0 high, 5 medium, 0 low)

## ✔ V42-ComponentIntentDriftDetector: ComponentIntent Drift Detector (advisory — Semantic IR v2 componentIntent vs. real generated output)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 1287ms
- **Policy version:** applied

### Checks

- ⚠ componentIntent vs. generated-output drift scan complete (detection only — no repair applied) — 0 real drift finding(s) across 9 screen(s)

## ✔ V43-PaginationOwnershipDetector: Pagination Ownership Detector (advisory — a table-owned pagination control re-rendered as its own independent DOM element)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 697ms
- **Policy version:** applied

### Checks

- ⚠ Pagination duplication scan complete (detection only — no repair applied) — 12 real finding(s) across 8 screen(s)

## ✔ V44-InterSectionSpacingDetector: Inter-Section Spacing Detector (advisory — a real Figma-authored gap between adjacent sections collapsed in generation)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 908ms
- **Policy version:** applied

### Checks

- ⚠ Inter-section spacing scan complete (detection only — no repair applied) — 0 real finding(s) across 0 screen(s)

## ✔ V52-InterSectionSpacingRepair: Inter-Section Spacing Repair (advisory — high-confidence collapsed Figma-authored section gap auto-corrected via simulation-confirmed sequential-flow fix; medium/low-confidence findings reported only)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 25ms
- **Policy version:** applied

### Checks

- ⚠ High-confidence inter-section spacing gaps auto-corrected (simulation-confirmed net drift improvement, zero regressions); medium/low-confidence findings reported only — 0 edit(s) applied across 0 route(s) (confidence: 0 high, 0 medium, 0 low)

## ✔ V45-InteractionReadinessValidator: Interaction Readiness Validator (advisory — real Playwright actionability/focus/pointer-events/overlay/accessible-name checks)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 105209ms
- **Policy version:** applied

### Checks

- ⚠ Interaction readiness scan complete (detection only — deterministic repair, when reachable, already ran at Phase 0.75) — 94 real finding(s) across 9 route(s); 0 unresolved action stub(s)

## ✔ V33-VisualDeltaEngine: Visual Delta Engine (advisory — unifies all deterministic finding sources into one canonical report)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 19ms
- **Policy version:** applied

### Checks

- ⚠ Canonical Visual Delta Report generated from all available deterministic finding sources — 255 delta(s) from 15/17 available source(s) — 45 repairable, 6 already repaired

## ✔ V34-LLMDeltaClassifier: LLM Delta Classifier (opt-in — real vision-LLM classification/root-cause/repair-routing; never applies a repair)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 1ms
- **Policy version:** applied

### Checks

- ⚠ LLM Delta Classifier (real vision-LLM calls, classification only — never applies a repair) — Skipped — opt-in only, set thresholds.enabled=true to run (this gate can incur real LLM API cost)

## ✔ V35-LLMRepairPlanner: LLM Repair Planner (opt-in — structured repair plan only; never modifies source, never applies a repair)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 10ms
- **Policy version:** applied

### Checks

- ⚠ LLM Repair Planner (structured repair plan — planning only, never modifies source) — Skipped — opt-in only, set thresholds.enabled=true to run

## ✔ V36-LLMPatchCandidateGenerator: LLM Patch Candidate Generator (opt-in — CSS-only patch candidates for dashboard/card-grid/typography; never modifies source, never applies a patch)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 1ms
- **Policy version:** applied

### Checks

- ⚠ LLM Patch Candidate Generator (real text-LLM calls, generates candidates only — never applies a patch) — Skipped — opt-in only, set thresholds.enabled=true to run (this gate can incur real LLM API cost)

## ✔ V37-PatchValidation: Patch Validation Framework (opt-in — evaluates patch candidates as pass/fail/needs-review; never applies one, never modifies source)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 11ms
- **Policy version:** applied

### Checks

- ⚠ Patch Validation Framework (deterministic, no LLM call — evaluates candidates only, never applies one) — Skipped — opt-in only, set thresholds.enabled=true to run

## ✔ V38-RepairEffectivenessLearning: Repair Effectiveness Learning Framework (opt-in — category/owner effectiveness rollups + auto-application readiness tiers; learns only, never executes a repair)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 11ms
- **Policy version:** applied

### Checks

- ⚠ Repair Effectiveness Learning Framework (deterministic, no LLM call — learns from history only, never executes a repair) — Skipped — opt-in only, set thresholds.enabled=true to run

## ✔ V41-LLMControlledPatchExecution: LLM Controlled Patch Execution (opt-in — real sandbox apply/build/render/compare; accepted results applied to the real generated project)

- **Result:** Passed
- **Blocking:** No
- **Duration:** 9ms
- **Policy version:** applied

### Checks

- ⚠ LLM Controlled Patch Execution (real sandbox apply/build/render/compare — the only stage that writes to the real project) — Skipped — opt-in only, set thresholds.enabled=true to run (real dev-server builds + screenshots per candidate)

## ✔ V5-Visual: Quality: Visual Fidelity

- **Result:** Passed
- **Blocking:** No
- **Duration:** 3ms
- **Policy version:** applied

### Checks

- ✔ Report is valid JSON
- ⚠ Some screens below fidelity threshold — 4 screen(s) below threshold — avg fidelity 92.4%
- ✔ No severely broken screens
- ✖ Every screen's fidelity ≥ 99% (pass mark) — 4 screen(s) below 99%: 01 · Analyst Queue 90.6%, 03 · Edit Line 96.4%, 04 · Alternates Panel 96.2%, 06 · Discount Approvals 86.3%
- ✔ Average fidelity score above floor (5%) — screens rendered at all
- ✔ No screen has a critical structural fidelity failure (sibling overlap, extraneous off-route content, unexpected vertical expansion)

