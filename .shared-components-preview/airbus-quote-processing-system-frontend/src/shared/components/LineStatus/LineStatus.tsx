import './LineStatus.css';

/**
 * Line status — generated from Figma (repeated frame "Line status").
 */
export interface LineStatusProps {
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function LineStatus({ className, onClick }: LineStatusProps) {
  return (
    <div className={["sc-line-status sc-line-status__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <img className="sc-line-status__n1" src="/vectors/icon-lock-2.svg" alt="" aria-hidden="true" width={12} height={12} />
      <span className="sc-line-status__n2">{"Line Held"}</span>
    </div>
  );
}
