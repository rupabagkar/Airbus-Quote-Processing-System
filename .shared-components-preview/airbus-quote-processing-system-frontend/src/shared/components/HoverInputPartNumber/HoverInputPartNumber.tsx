import './HoverInputPartNumber.css';

/**
 * Hover/Input/Part Number — generated from Figma (component set "Hover/Input/Part Number").
 */
export interface HoverInputPartNumberProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function HoverInputPartNumber({ state = "Hover", className, onClick }: HoverInputPartNumberProps) {
  return (
    <div className={["sc-hover-input-part-number sc-hover-input-part-number__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <span className="sc-hover-input-part-number__n1">{"Part Number *"}</span>
      <div className="sc-hover-input-part-number__n2">
        <span className="sc-hover-input-part-number__n3">{"3214552-3"}</span>
        <span className="sc-hover-input-part-number__n4">{"9 / 40"}</span>
      </div>
      <span className="sc-hover-input-part-number__n5">{"Required. Max 40 characters."}</span>
    </div>
  );
}
