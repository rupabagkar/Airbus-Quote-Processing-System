import './Warehouse.css';

/**
 * Warehouse — generated from Figma (repeated frame "Warehouse").
 */
export interface WarehouseProps {
  /** Figma: label */
  label?: string;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function Warehouse({ label = "Hamburg (HAM)", className, onClick }: WarehouseProps) {
  return (
    <div className={["sc-warehouse sc-warehouse__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <div className="sc-warehouse__n1">
        <img className="sc-warehouse__n2" src="/vectors/icon-map-pin.svg" alt="" aria-hidden="true" width={12} height={12} />
        <span className="sc-warehouse__n3">{label}</span>
      </div>
    </div>
  );
}
