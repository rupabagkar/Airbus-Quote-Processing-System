import './HoverSegmentFollowUp2.css';

/**
 * Hover/Segment · Follow-up — generated from Figma (component set "Hover/Segment · Follow-up").
 */
export interface HoverSegmentFollowUp2Props {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverSegmentFollowUp2({ state = "Hover", className, onClick }: HoverSegmentFollowUp2Props) {
  return (
    <div className={["sc-hover-segment-follow-up2 sc-hover-segment-follow-up2__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-segment-follow-up2__n1">{"Superseded"}</span>
      <div className="sc-hover-segment-follow-up2__n2">
        <span className="sc-hover-segment-follow-up2__n3">{"3"}</span>
      </div>
    </div>
  );
}
