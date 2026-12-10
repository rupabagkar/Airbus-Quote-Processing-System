import './AOGChip.css';
import { Icon } from '../Icon';

/**
 * AOG chip — generated from Figma (repeated frame "AOG chip").
 */
export interface AOGChipProps {
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function AOGChip({ className, onClick }: AOGChipProps) {
  return (
    <div className={["sc-aog-chip sc-aog-chip__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <Icon name="alert" size={12} className="sc-aog-chip__n1" />
      <span className="sc-aog-chip__n2">{"AOG"}</span>
    </div>
  );
}
