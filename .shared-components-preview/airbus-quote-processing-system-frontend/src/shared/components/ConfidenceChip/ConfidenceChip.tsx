import './ConfidenceChip.css';
import { Icon, type IconName } from '../Icon';

/**
 * Confidence chip — generated from Figma (repeated frame "Confidence chip").
 */
export interface ConfidenceChipProps {
  /** Figma: label */
  label?: string;
  /** Figma: icon */
  icon?: IconName;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function ConfidenceChip({ label = "97%", icon, className, onClick }: ConfidenceChipProps) {
  return (
    <div className={["sc-confidence-chip sc-confidence-chip__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <Icon name={icon ?? "check"} size={12} className="sc-confidence-chip__n1" />
      <span className="sc-confidence-chip__n2">{label}</span>
    </div>
  );
}
