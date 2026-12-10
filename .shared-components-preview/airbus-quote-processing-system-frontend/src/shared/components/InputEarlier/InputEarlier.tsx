import './InputEarlier.css';
import { Icon, type IconName } from '../Icon';

/**
 * Input (earlier) — generated from Figma (component set "Input (earlier)").
 */
export interface InputEarlierProps {
  /** Figma: Show chevron#127:466 */
  showChevron?: boolean;
  /** Figma: Icon#127:461 */
  icon?: IconName;
  /** Figma: Label#127:431 */
  label?: string;
  /** Figma: Show helper#127:451 */
  showHelper?: boolean;
  /** Figma: Show icon#127:456 */
  showIcon?: boolean;
  /** Figma: Show label#127:436 */
  showLabel?: boolean;
  /** Figma: Value#127:441 */
  value?: string;
  /** Figma: Helper#127:446 */
  helper?: string;
  /** Figma: State */
  state?: "Default";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function InputEarlier({ showChevron = false, icon, label = "Label", showHelper = false, showIcon = true, showLabel = false, value = "Search customer, subject or RFQ ID", helper = "Helper text", state = "Default", className, onClick }: InputEarlierProps) {
  return (
    <div className={["sc-input-earlier sc-input-earlier__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      {showLabel && (
        <span className="sc-input-earlier__n1">{label}</span>
      )}
      <div className="sc-input-earlier__n2">
        {showIcon && (
          <Icon name={icon ?? "search"} size={16} className="sc-input-earlier__n3" />
        )}
        <span className="sc-input-earlier__n4">{value}</span>
        {showChevron && (
          <Icon name="chevron-down" size={16} className="sc-input-earlier__n5" />
        )}
      </div>
      {showHelper && (
        <span className="sc-input-earlier__n6">{helper}</span>
      )}
    </div>
  );
}
