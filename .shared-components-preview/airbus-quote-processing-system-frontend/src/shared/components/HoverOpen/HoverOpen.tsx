import './HoverOpen.css';

/**
 * Hover/Open — generated from Figma (component set "Hover/Open").
 */
export interface HoverOpenProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverOpen({ state = "Hover", className, onClick }: HoverOpenProps) {
  return (
    <div className={["sc-hover-open sc-hover-open__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-open__n1">{"Open"}</span>
      <img className="sc-hover-open__n2" src="/vectors/icon-external-link.svg" alt="" aria-hidden="true" width={12} height={12} />
    </div>
  );
}
