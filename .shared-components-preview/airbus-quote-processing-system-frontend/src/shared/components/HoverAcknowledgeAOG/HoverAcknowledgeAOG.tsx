import './HoverAcknowledgeAOG.css';
import { Icon } from '../Icon';

/**
 * Hover/Acknowledge AOG — generated from Figma (component set "Hover/Acknowledge AOG").
 */
export interface HoverAcknowledgeAOGProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverAcknowledgeAOG({ state = "Hover", className, onClick }: HoverAcknowledgeAOGProps) {
  return (
    <div className={["sc-hover-acknowledge-aog sc-hover-acknowledge-aog__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <Icon name="check" size={16} className="sc-hover-acknowledge-aog__n1" />
      <span className="sc-hover-acknowledge-aog__n2">{"Acknowledge AOG"}</span>
    </div>
  );
}
