import './HoverSegmentNonRFQ.css';

/**
 * Hover/Segment · Non-RFQ — generated from Figma (component set "Hover/Segment · Non-RFQ").
 */
export interface HoverSegmentNonRFQProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverSegmentNonRFQ({ state = "Hover", className, onClick }: HoverSegmentNonRFQProps) {
  return (
    <div className={["sc-hover-segment-non-rfq sc-hover-segment-non-rfq__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-segment-non-rfq__n1">{"Non-RFQ"}</span>
      <div className="sc-hover-segment-non-rfq__n2">
        <span className="sc-hover-segment-non-rfq__n3">{"15"}</span>
      </div>
    </div>
  );
}
