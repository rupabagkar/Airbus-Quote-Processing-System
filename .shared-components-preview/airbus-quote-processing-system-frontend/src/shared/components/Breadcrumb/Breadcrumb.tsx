import './Breadcrumb.css';
import { Icon } from '../Icon';

/**
 * Breadcrumb — generated from Figma (repeated frame "Breadcrumb").
 */
export interface BreadcrumbProps {
  /** Figma: label */
  label?: string;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function Breadcrumb({ label = "Extracted Lines", className, onClick }: BreadcrumbProps) {
  return (
    <div className={["sc-breadcrumb sc-breadcrumb__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-breadcrumb__n1">{"Analyst Queue"}</span>
      <Icon name="chevron-right" size={14} className="sc-breadcrumb__n2" />
      <span className="sc-breadcrumb__n3">{"RFQ-2026-04817"}</span>
      <Icon name="chevron-right" size={14} className="sc-breadcrumb__n4" />
      <span className="sc-breadcrumb__n5">{label}</span>
    </div>
  );
}
