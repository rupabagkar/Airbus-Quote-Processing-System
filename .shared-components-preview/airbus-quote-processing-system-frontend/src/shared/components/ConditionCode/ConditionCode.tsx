import './ConditionCode.css';
import { PillEarlier } from '../PillEarlier';

/**
 * Condition Code — generated from Figma (repeated frame "Condition Code").
 */
export interface ConditionCodeProps {
  /** Figma: label */
  label?: string;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function ConditionCode({ label = "NE", className, onClick }: ConditionCodeProps) {
  return (
    <div className={["sc-condition-code sc-condition-code__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <PillEarlier showDot={false} label={"NE"} tone={"Success"} className="sc-condition-code__n1" />
    </div>
  );
}
