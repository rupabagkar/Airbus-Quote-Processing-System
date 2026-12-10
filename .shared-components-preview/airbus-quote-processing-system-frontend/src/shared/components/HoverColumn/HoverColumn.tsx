import './HoverColumn.css';

/**
 * Hover/Column — generated from Figma (component set "Hover/Column").
 */
export interface HoverColumnProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverColumn({ state = "Hover", className, onClick }: HoverColumnProps) {
  return (
    <div className={["sc-hover-column sc-hover-column__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-column__n1">{"ABS0367-030"}</span>
      <span className="sc-hover-column__n2">{"Superseded"}</span>
    </div>
  );
}
