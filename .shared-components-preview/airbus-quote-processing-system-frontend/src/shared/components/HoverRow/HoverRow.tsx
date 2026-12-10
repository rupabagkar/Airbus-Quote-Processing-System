import './HoverRow.css';
import { Icon } from '../Icon';

/**
 * Hover/Row — generated from Figma (component set "Hover/Row").
 */
export interface HoverRowProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverRow({ state = "Hover", className, onClick }: HoverRowProps) {
  return (
    <div className={["sc-hover-row sc-hover-row__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-row__n1">{"No Match"}</span>
      <div className="sc-hover-row__n2">
        <Icon name="alert" size={14} className="sc-hover-row__n3" />
      </div>
    </div>
  );
}
