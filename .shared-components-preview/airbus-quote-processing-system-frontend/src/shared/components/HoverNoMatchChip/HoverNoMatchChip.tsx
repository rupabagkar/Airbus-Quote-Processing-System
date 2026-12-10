import './HoverNoMatchChip.css';
import { Icon } from '../Icon';

/**
 * Hover/No Match chip — generated from Figma (component set "Hover/No Match chip").
 */
export interface HoverNoMatchChipProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverNoMatchChip({ state = "Hover", className, onClick }: HoverNoMatchChipProps) {
  return (
    <div className={["sc-hover-no-match-chip sc-hover-no-match-chip__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <Icon name="alert" size={12} className="sc-hover-no-match-chip__n1" />
      <span className="sc-hover-no-match-chip__n2">{"No Match"}</span>
    </div>
  );
}
