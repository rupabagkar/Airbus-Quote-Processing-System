import './PillEarlier.css';

/**
 * Pill (earlier) — generated from Figma (component set "Pill (earlier)").
 */
export interface PillEarlierProps {
  /** Figma: Show dot#127:478 */
  showDot?: boolean;
  /** Figma: Label#127:471 */
  label?: string;
  /** Figma: Tone */
  tone?: "Primary" | "Warning" | "Neutral" | "Info" | "Success";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function PillEarlier({ showDot = true, label = "New", tone = "Primary", className, onClick }: PillEarlierProps) {
  return (
    <div className={["sc-pill-earlier sc-pill-earlier__n0", className].filter(Boolean).join(' ')} data-tone={tone} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      {showDot && (
        <span className="sc-pill-earlier__n1" aria-hidden="true" />
      )}
      <span className="sc-pill-earlier__n2">{label}</span>
    </div>
  );
}
