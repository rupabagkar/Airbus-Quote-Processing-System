import './RowRFQ.css';
import { ButtonEarlier } from '../ButtonEarlier';
import { PillEarlier } from '../PillEarlier';

/**
 * Row · RFQ-2026-04823 — generated from Figma (repeated frame "Row · RFQ-2026-04823").
 */
export interface RowRFQProps {
  /** Figma: label */
  label?: string;
  /** Figma: label2 */
  label2?: string;
  /** Figma: label3 */
  label3?: string;
  /** Figma: label4 */
  label4?: string;
  /** Figma: label5 */
  label5?: string;
  /** Figma: label6 */
  label6?: string;
  /** Figma: label7 */
  label7?: string;
  /** Figma: label8 */
  label8?: string;
  /** Figma: label9 */
  label9?: string;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function RowRFQ({ label = "RFQ-2026-04823", label2 = "easyJet Engineering", label3 = "A2721100100", label4 = "10.0%", label5 = "+5.0 pts", label6 = "15.0%", label7 = "Lukas Vogel", label8 = "09 Dec 2026, 08:31", label9 = "Waiting 2 h 23 min", className, onClick }: RowRFQProps) {
  return (
    <div className={["sc-row-rfq sc-row-rfq__n0", className].filter(Boolean).join(' ')} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <div className="sc-row-rfq__n1" />
      <div className="sc-row-rfq__n2">
        <span className="sc-row-rfq__n3">{label}</span>
      </div>
      <div className="sc-row-rfq__n4">
        <span className="sc-row-rfq__n5">{label2}</span>
      </div>
      <div className="sc-row-rfq__n6">
        <div className="sc-row-rfq__n7">
          <span className="sc-row-rfq__n8">{label3}</span>
        </div>
      </div>
      <div className="sc-row-rfq__n9">
        <span className="sc-row-rfq__n10">{label4}</span>
      </div>
      <div className="sc-row-rfq__n11">
        <div className="sc-row-rfq__n12">
          <div className="sc-row-rfq__n13">
            <img className="sc-row-rfq__n14" src="/vectors/icon-arrow-up-2.svg" alt="" aria-hidden="true" width={12} height={12} />
            <span className="sc-row-rfq__n15">{label5}</span>
          </div>
          <span className="sc-row-rfq__n16">{label6}</span>
        </div>
      </div>
      <div className="sc-row-rfq__n17">
        <span className="sc-row-rfq__n18">{label7}</span>
      </div>
      <div className="sc-row-rfq__n19">
        <span className="sc-row-rfq__n20">{label8}</span>
        <span className="sc-row-rfq__n21">{label9}</span>
      </div>
      <div className="sc-row-rfq__n22">
        <PillEarlier showDot={true} label={"Pending"} tone={"Warning"} className="sc-row-rfq__n23" />
        <div className="sc-row-rfq__n26">
          <img className="sc-row-rfq__n27" src="/vectors/icon-lock-3.svg" alt="" aria-hidden="true" width={12} height={12} />
          <span className="sc-row-rfq__n28">{"Line Held"}</span>
        </div>
      </div>
      <div className="sc-row-rfq__n29">
        <ButtonEarlier icon={"chevron-right"} iconRight={"chevron-right"} showIconRight={true} showIcon={false} label={"Review"} variant={"Secondary"} state={"Default"} size={"Small"} className="sc-row-rfq__n30" />
      </div>
    </div>
  );
}
