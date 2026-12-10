import './DeltaChip.css';

/**
 * Delta chip — generated from Figma (repeated frame "Delta chip").
 */
export interface DeltaChipProps {
  /** Figma: label */
  label?: string;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function DeltaChip({ label = "+6.5 pts", className, onClick }: DeltaChipProps) {
  return (
    <div className={["sc-delta-chip sc-delta-chip__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <img className="sc-delta-chip__n1" src="/vectors/icon-arrow-up.svg" alt="" aria-hidden="true" width={12} height={12} />
      <span className="sc-delta-chip__n2">{label}</span>
    </div>
  );
}
