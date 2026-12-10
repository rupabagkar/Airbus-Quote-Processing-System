import './HoverSegmentNeedsReview.css';

/**
 * Hover/Segment · Needs Review — generated from Figma (component set "Hover/Segment · Needs Review").
 */
export interface HoverSegmentNeedsReviewProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverSegmentNeedsReview({ state = "Hover", className, onClick }: HoverSegmentNeedsReviewProps) {
  return (
    <div className={["sc-hover-segment-needs-review sc-hover-segment-needs-review__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-segment-needs-review__n1">{"Needs Review (3)"}</span>
    </div>
  );
}
