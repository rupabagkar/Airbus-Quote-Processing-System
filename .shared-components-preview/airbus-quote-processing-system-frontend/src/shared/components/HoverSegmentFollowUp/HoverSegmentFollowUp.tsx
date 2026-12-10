import './HoverSegmentFollowUp.css';

/**
 * Hover/Segment · Follow-up — generated from Figma (component set "Hover/Segment · Follow-up").
 */
export interface HoverSegmentFollowUpProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverSegmentFollowUp({ state = "Hover", className, onClick }: HoverSegmentFollowUpProps) {
  return (
    <div className={["sc-hover-segment-follow-up sc-hover-segment-follow-up__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-segment-follow-up__n1">{"Follow-up"}</span>
      <div className="sc-hover-segment-follow-up__n2">
        <span className="sc-hover-segment-follow-up__n3">{"9"}</span>
      </div>
    </div>
  );
}
