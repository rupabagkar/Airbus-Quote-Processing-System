# Shared components

Generated from the Figma design and reviewed in Agent Studio. The list of what was selected (and
deselected) is in `components.manifest.json`; generated screens use these components in place of
their copies in the design.

Import from this folder, e.g. `import { Button } from '../shared/components';` (adjust the relative path).

| Component | From Figma | Props |
|---|---|---|
| `<ButtonEarlier>` | component set "Button (earlier)" | iconRight, icon, showIcon, showIconRight, label, variant (Ghost / Primary / Tonal / Secondary), state (Default / Disabled), size (Small / Medium / Large) |
| `<IconButton>` | component set "Icon button" | variant (Secondary), state (Default), size (Small) |
| `<IconButtonEarlier>` | component set "Icon button (earlier)" | icon, variant (Secondary / Ghost), state (Disabled / Default), size (Small / Medium) |
| `<InputEarlier>` | component set "Input (earlier)" | showChevron, icon, label, showHelper, showIcon, showLabel, value, helper, state (Default) |
| `<HoverNoMatchChip>` | component set "Hover/No Match chip" | state (Default / Hover) |
| `<DeltaChip>` | repeated frame "Delta chip" | label |
| `<AOGChip>` | repeated frame "AOG chip" | — |
| `<ConfidenceChip>` | repeated frame "Confidence chip" | label, icon |
| `<HoverInputPartNumber>` | component set "Hover/Input/Part Number" | state (Default / Hover) |
| `<PillEarlier>` | component set "Pill (earlier)" | showDot, label, tone (Primary / Warning / Neutral / Info / Success) |
| `<LineStatus>` | repeated frame "Line status" | — |
| `<Breadcrumb>` | repeated frame "Breadcrumb" | label |
| `<HoverColumn>` | component set "Hover/Column" | state (Default / Hover) |
| `<HoverRow>` | component set "Hover/Row" | state (Default / Hover) |
| `<RowRFQ>` | repeated frame "Row · RFQ-2026-04823" | label, label2, label3, label4, label5, label6, label7, label8, label9 |
| `<AppShell>` | component "App shell" | variant (Satair Quote Desk/Sidebar / Satair Quote Desk/Sidebar header), icon |
| `<HoverOpen>` | component set "Hover/Open" | state (Default / Hover) |
| `<HoverAcknowledgeAOG>` | component set "Hover/Acknowledge AOG" | state (Default / Hover) |
| `<HoverActionBar>` | component set "Hover/Action bar" | state (Default / Hover) |
| `<HoverSegmentFollowUp>` | component set "Hover/Segment · Follow-up" | state (Default / Hover) |
| `<HoverSegmentFollowUp2>` | component set "Hover/Segment · Follow-up" | state (Default / Hover) |
| `<HoverSegmentNeedsReview>` | component set "Hover/Segment · Needs Review" | state (Default / Hover) |
| `<HoverSegmentNonRFQ>` | component set "Hover/Segment · Non-RFQ" | state (Default / Hover) |
| `<HoverSegmentNonRFQ2>` | component set "Hover/Segment · Non-RFQ" | state (Default / Hover) |
| `<ConditionCode>` | repeated frame "Condition Code" | label |
| `<Warehouse>` | repeated frame "Warehouse" | label |

**Icons** (`<Icon name="…" />`, files in `public/icons`): alert, arrow-down, bell, box, check, chevron-down, chevron-left, chevron-right, clock, file, globe, inbox, info, layers, list, mail, refresh, search, tag, x.

Variants are applied through `data-*` attributes on the root element; vector artwork inside components is drawn from `public/vectors/<name>.svg`, in its own colours.
