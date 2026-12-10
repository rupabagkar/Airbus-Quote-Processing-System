import './HoverSegmentNonRFQ2.css';

/**
 * Hover/Segment · Non-RFQ — generated from Figma (component set "Hover/Segment · Non-RFQ").
 */
export interface HoverSegmentNonRFQ2Props {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverSegmentNonRFQ2({ state = "Hover", className, onClick }: HoverSegmentNonRFQ2Props) {
  return (
    <div className={["sc-hover-segment-non-rfq2 sc-hover-segment-non-rfq2__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-segment-non-rfq2__n1">{"No Match"}</span>
      <div className="sc-hover-segment-non-rfq2__n2">
        <span className="sc-hover-segment-non-rfq2__n3">{"2"}</span>
      </div>
    </div>
  );
}
