# Pipeline Summary

**Generated:** 2026-12-10T16:45:14.087Z

## Result: ✔ SUCCESS

## Agents

| Agent | Status | Duration |
|-------|--------|----------|
| StoryPlanner | ✔ Passed | 264.6s |
| ProjectArchitect | ✔ Passed | 0.4s |
| UIUXAnalyser | ✔ Passed | 16.8s |
| SemanticContextExtractionAgent | ✔ Passed | 292.5s |
| HierarchyPreservationAgent | ✔ Passed | 1.3s |
| SemanticFusionAgent | ✔ Passed | 132.4s |
| AssetManager | ✔ Passed | 0.2s |
| APIContractPrepass | ✔ Passed | 24.3s |
| APIAgent | ✔ Passed | 25.1s |
| UIBuilder | ✔ Passed | 418.1s |
| SecurityAuditor | ✔ Passed | 49.1s |
| QualityAgent | ✔ Passed | 0.8s |
| TestingAgent | ✔ Passed | 85.6s |
| PerformanceOptimizationAgent | ✔ Passed | 0.3s |
| AccessibilityAuditorAgent | ✔ Passed | 0.3s |
| SEOOptimizationAgent | ✔ Passed | 0.4s |
| VisualRegressionTestingAgent | ✔ Passed | 0.4s |
| NavigationGraphValidator | ✔ Passed | 1.4s |
| GeometryCorrector | ✔ Passed | 0.5s |
| VisualValidator | ✔ Passed | 138.7s |
| NavigationPatcher | ✔ Passed | 0.5s |
| BrownfieldRouteManager | ✔ Passed | 0.2s |
| ConfidenceAuditor | ✔ Passed | 0.7s |
| ErrorRecoveryAgent | ✔ Passed | 0.2s |
| AngularModernizer | ✔ Passed | 1.6s |
| DependencyInstaller | ✔ Passed | 2.6s |
| UIQualityGates | ✔ Passed | — |
| ClosedLoopUIRepair | ✔ Passed | — |

## Validation Gates

| Gate | Label | Blocking | Result |
|------|-------|----------|--------|
| V0-Scaffold | P0: Scaffold Validation (install/build/run the bare scaffold) | Yes | ✔ Passed |
| V1 | Design Structural (empty screens = hard block) | Yes | ✔ Passed |
| V1.2 | Hierarchy Quality (confidence > 75%) | No | ✔ Passed |
| V2-API | API Boundary | Yes | ✔ Passed |
| V-Backend | Backend Contract (advisory — starts the generated server, calls every endpoint) | No | ✔ Passed |
| V2-UI | UI Boundary | Yes | ✔ Passed |
| V-Fresh | Fresh Workspace Validation (cache-hit runs made visible, not silent) | No | ✔ Passed |
| V3 | Security (BLOCKING on critical findings) | Yes | ✔ Passed |
| V5-Repair | Quality: Screen Repair | No | ✔ Passed |
| V8 | Compile Check (tsc) — PRODUCTION ENFORCED: blocks on TypeScript errors | Yes | ✔ Passed |
| V-Standards | Code Standards (advisory — runs the projects' own linters) | No | ✔ Passed |
| V4 | Quality | No | ✔ Passed |
| V-Trace | Rule Trace (advisory — the story plan's stated texts and endpoints in the generated code) | No | ⚠ Warning |
| V7 | Quality: Navigation Graph | No | ✔ Passed |
| V5-Visual | Quality: Visual Fidelity | No | ✔ Passed |
| V6 | Confidence Audit | No | ✔ Passed |
| V9 | Dependencies Installed (PRODUCTION ENFORCED: blocks on npm install failure) | Yes | ✔ Passed |
| V10-CSS | CSS Validation (PostCSS/Tailwind — production build, not just tsc) | Yes | ✔ Passed |
| V11-Build | Build Validation (npm run build must succeed) | Yes | ✔ Passed |
| V12-Startup | Runtime Startup Validation (npm run dev must boot and serve 200s) | Yes | ✔ Passed |
| V13-Routes | Route Availability (every current screen must have a working route) | Yes | ✔ Passed |
| V14-Freshness | Generated Output Freshness (advisory — flags output that predates a since-landed generator fix) | No | ✔ Passed |
| V15-LiveDomGeometry | Live DOM Geometry (first-class — real-browser overlap/clipping/hidden-control/region-collision/height-mismatch/detached-region/overflow checks) | No | ⚠ Warning |
| V16-RelativeGeometry | Relative Geometry Fidelity (advisory — per-node Figma-vs-rendered position/size/overlap drift) | No | ✔ Passed |
| V17-MacroLayout | Macro Layout (advisory — page-level region ownership/orientation/composition checks) | No | ✔ Passed |
| V18-InteractiveComponentReadiness | Interactive Component Readiness (advisory — upload-trigger wiring, button clickability, radio/tab/label/table-cell semantics) | No | ✔ Passed |
| V19-RegionOwnershipDrift | Region Ownership Drift (advisory — declared region membership/order vs. rendered DOM, both frameworks) | No | ✔ Passed |
| V32-RegionOwnershipReconciliation | Region Ownership Reconciliation (advisory — drift findings classified and routed to generator vs. confirmed no-action-needed) | No | ✔ Passed |
| V20-LayoutIntentDiagnostics | Layout Intent Diagnostics (advisory — no-scroll-owner-for-overflow / duplicate-scroll-owner build-time lint) | No | ✔ Passed |
| V21-HierarchyOrderDrift | Hierarchy Order Drift (advisory — declared reading order/nesting vs. rendered DOM) | No | ✔ Passed |
| V22-SpacingFidelity | Spacing Fidelity (advisory — fully-collapsed gaps + partial drift vs. Figma-authored itemSpacing) | No | ✔ Passed |
| V23-ZoomStability | Zoom Stability (advisory — 80/90/100/110/125/150/175% zoom matrix: title/header center stability, region-escape-under-zoom, table/interaction/overflow checks) | No | ✔ Passed |
| V24-ProjectCorpusRegression | Project Corpus Regression (advisory, OPT-IN via thresholds.enabled=true — 5-project dashboard/table/form/nav/responsive-heavy regression fence; off by default, expensive) | No | ✔ Passed |
| V25-LayoutOwnership | Layout Ownership (advisory — declared-vs-actual DOM ownership: parent-under-reserves, overlay-in-flow, expanded-content-under-measured, flow-chain-break, duplicate scroll ownership, width/height collapse) | No | ✔ Passed |
| V31-LayoutOwnershipRepair | Layout Ownership Repair (advisory — width-collapse/container-height-mismatch/flow-chain-break auto-corrected; overlay-in-flow/scroll-ownership-conflict reported only) | No | ✔ Passed |
| V26-ActiveScreenStateBoundary | Active Screen-State Boundary (advisory — extraneous off-route content, unexpected vertical expansion vs. Figma-authored frame height) | No | ✔ Passed |
| V27-AssetResolution | Image Asset Resolution (blocking — every generated page file is re-scanned and repaired post-generation regardless of which branch produced it; fails if a visible asset with a confirmed local file still ships unresolved, or a primary image asset is unresolved with no local file available) | No | ✔ Passed |
| V28-ContainerLeafCollapse | Container-vs-Leaf Flattening (blocking — a real multi-control container collapsed into a single flattened image, silently dropping its real interactive children) | No | ✔ Passed |
| V46-StructuralCompleteness | Structural Region Completeness (blocking — a required CARD_GRID/CARD/TABLE/FORM/TAB_LIST region present in Design IR vanishes entirely from every generated page file) | No | ✔ Passed |
| V47-InteractionAudit | Interaction Audit (advisory — AST-based onClick/role/tabIndex/aria-label wiring, dead-click/no-visible-feedback detection) | No | ✔ Passed |
| V29-IconFidelity | Icon Fidelity (advisory — icon rendered box vs. Figma-authored bounds, >5% divergence) | No | ✔ Passed |
| V30-ComponentPositionRepair | Component Position Repair (advisory — high-confidence Figma-vs-rendered drift auto-corrected; medium/low-confidence findings reported only) | No | ✔ Passed |
| V48-ContainerHeightRepair | Container Height Repair (advisory — high-confidence min-height mismatch auto-corrected via simulation-confirmed cross-axis-centering fix; medium/low-confidence findings reported only) | No | ✔ Passed |
| V49-RepeatedRowHeightRepair | Repeated-Row Height Repair (advisory — high-confidence repeated-row cumulative drift auto-corrected; medium/low-confidence findings reported only) | No | ✔ Passed |
| V50-VisualFidelityRepair | Visual Fidelity Repair (advisory — button height, spacing, icon alignment, border/token fallback, and navigation/modal/dropdown/occlusion structural fixes auto-applied where a real, unambiguous defect was found) | No | ✔ Passed |
| V39-IconTextStackingDetector | Icon+Text Stacking Detector (advisory — Figma horizontal icon/label pairs rendered stacked) | No | ✔ Passed |
| V40-RowVariantStructureDetector | Row-Variant Structure Mismatch Detector (advisory — repeated row/list-item fill, height, action-icon-side drift) | No | ✔ Passed |
| V51-IconTextStackingRepair | Icon+Text Stacking Repair (advisory — high-confidence flex-direction/items-center correction for a Figma horizontal icon/label pair rendered stacked; medium/low-confidence findings reported only) | No | ✔ Passed |
| V42-ComponentIntentDriftDetector | ComponentIntent Drift Detector (advisory — Semantic IR v2 componentIntent vs. real generated output) | No | ✔ Passed |
| V43-PaginationOwnershipDetector | Pagination Ownership Detector (advisory — a table-owned pagination control re-rendered as its own independent DOM element) | No | ✔ Passed |
| V44-InterSectionSpacingDetector | Inter-Section Spacing Detector (advisory — a real Figma-authored gap between adjacent sections collapsed in generation) | No | ✔ Passed |
| V52-InterSectionSpacingRepair | Inter-Section Spacing Repair (advisory — high-confidence collapsed Figma-authored section gap auto-corrected via simulation-confirmed sequential-flow fix; medium/low-confidence findings reported only) | No | ✔ Passed |
| V45-InteractionReadinessValidator | Interaction Readiness Validator (advisory — real Playwright actionability/focus/pointer-events/overlay/accessible-name checks) | No | ✔ Passed |
| V33-VisualDeltaEngine | Visual Delta Engine (advisory — unifies all deterministic finding sources into one canonical report) | No | ✔ Passed |
| V34-LLMDeltaClassifier | LLM Delta Classifier (opt-in — real vision-LLM classification/root-cause/repair-routing; never applies a repair) | No | ✔ Passed |
| V35-LLMRepairPlanner | LLM Repair Planner (opt-in — structured repair plan only; never modifies source, never applies a repair) | No | ✔ Passed |
| V36-LLMPatchCandidateGenerator | LLM Patch Candidate Generator (opt-in — CSS-only patch candidates for dashboard/card-grid/typography; never modifies source, never applies a patch) | No | ✔ Passed |
| V37-PatchValidation | Patch Validation Framework (opt-in — evaluates patch candidates as pass/fail/needs-review; never applies one, never modifies source) | No | ✔ Passed |
| V38-RepairEffectivenessLearning | Repair Effectiveness Learning Framework (opt-in — category/owner effectiveness rollups + auto-application readiness tiers; learns only, never executes a repair) | No | ✔ Passed |
| V41-LLMControlledPatchExecution | LLM Controlled Patch Execution (opt-in — real sandbox apply/build/render/compare; accepted results applied to the real generated project) | No | ✔ Passed |
| V5-Visual | Quality: Visual Fidelity | No | ✔ Passed |

## Non-Blocking Warnings

### V-Trace: Rule Trace (advisory — the story plan's stated texts and endpoints in the generated code)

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

### V15-LiveDomGeometry: Live DOM Geometry (first-class — real-browser overlap/clipping/hidden-control/region-collision/height-mismatch/detached-region/overflow checks)

- ✖ No blocking live-DOM geometry findings (sibling overlap, interactive obstruction, hidden interactive control, region collision, page-level overflow) — 6 blocking finding(s) across 9 route(s): hidden-interactive-control@/analyst-queue, hidden-interactive-control@/rfq-detail, hidden-interactive-control@/extracted-lines, hidden-interactive-control@/part-resolution, hidden-interactive-control@/availability-pricing

