import './AppShell.css';
import { Icon, type IconName } from '../Icon';
import { IconButton } from '../IconButton';

/**
 * App shell — generated from Figma (component "App shell").
 */
export interface AppShellProps {
  /** Figma: variant */
  variant?: "Satair Quote Desk/Sidebar" | "Satair Quote Desk/Sidebar header";
  /** Figma: icon */
  icon?: IconName;
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
}

export function AppShell({ variant = "Satair Quote Desk/Sidebar", icon, className, onClick }: AppShellProps) {
  if (variant === "Satair Quote Desk/Sidebar header") {
    return (
      <div className={["sc-app-shell sc-app-shell__v1n0", className].filter(Boolean).join(' ')} data-variant={variant} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
        <div className="sc-app-shell__v1n1" />
        <div className="sc-app-shell__v1n2">
          <Icon name="clock" size={14} className="sc-app-shell__v1n3" />
          <span className="sc-app-shell__v1n4">{"Updated 09 Dec 2026, 09:42 UTC"}</span>
          <IconButton variant={"Secondary"} state={"Default"} size={"Small"} className="sc-app-shell__v1n5" />
        </div>
        <div className="sc-app-shell__v1n7">
          <Icon name="bell" size={18} className="sc-app-shell__v1n8" />
          <span className="sc-app-shell__v1n9" aria-hidden="true" />
        </div>
        <div className="sc-app-shell__v1n10" />
        <div className="sc-app-shell__v1n11">
          <div className="sc-app-shell__v1n12">
            <span className="sc-app-shell__v1n13">{"MS"}</span>
          </div>
          <div className="sc-app-shell__v1n14">
            <span className="sc-app-shell__v1n15">{"Mette Sørensen"}</span>
            <span className="sc-app-shell__v1n16">{"Sales Manager"}</span>
          </div>
        </div>
      </div>
    );
  }
  return (
    <div className={["sc-app-shell sc-app-shell__n0", className].filter(Boolean).join(' ')} data-variant={variant} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <div className="sc-app-shell__n1">
        <div className="sc-app-shell__n2">
          <div className="sc-app-shell__n3">
            <img className="sc-app-shell__n4" src="/vectors/vector.svg" alt="" aria-hidden="true" width={42} height={33} />
            <img className="sc-app-shell__n5" src="/vectors/vector-2.svg" alt="" aria-hidden="true" width={30} height={13} />
            <img className="sc-app-shell__n6" src="/vectors/vector-3.svg" alt="" aria-hidden="true" width={42} height={20} />
            <img className="sc-app-shell__n7" src="/vectors/vector-4.svg" alt="" aria-hidden="true" width={38} height={16} />
            <img className="sc-app-shell__n8" src="/vectors/vector-5.svg" alt="" aria-hidden="true" width={23} height={14} />
            <img className="sc-app-shell__n9" src="/vectors/vector-6.svg" alt="" aria-hidden="true" width={4} height={4} />
            <span className="sc-app-shell__n10">{"QUOTE"}</span>
            <img className="sc-app-shell__n11" src="/vectors/vector-7.svg" alt="" aria-hidden="true" width={13} height={4} />
            <img className="sc-app-shell__n12" src="/vectors/vector-8.svg" alt="" aria-hidden="true" width={7} height={7} />
            <img className="sc-app-shell__n13" src="/vectors/vector-9.svg" alt="" aria-hidden="true" width={3} height={2} />
            <img className="sc-app-shell__n14" src="/vectors/vector-10.svg" alt="" aria-hidden="true" width={47} height={3} />
            <img className="sc-app-shell__n15" src="/vectors/vector-11.svg" alt="" aria-hidden="true" width={31} height={16} />
          </div>
          <span className="sc-app-shell__n16">{"Satair Quote Desk"}</span>
        </div>
      </div>
      <div className="sc-app-shell__n17">
        <span className="sc-app-shell__n18">{"Sales"}</span>
      </div>
      <div className="sc-app-shell__n19">
        <Icon name={icon ?? "inbox"} size={18} className="sc-app-shell__n20" />
        <span className="sc-app-shell__n21">{"Analyst Queue"}</span>
        <div className="sc-app-shell__n22">
          <span className="sc-app-shell__n23">{"3 AOG"}</span>
        </div>
        <span className="sc-app-shell__n24" aria-hidden="true" />
      </div>
      <div className="sc-app-shell__n25">
        <Icon name="tag" size={18} className="sc-app-shell__n26" />
        <span className="sc-app-shell__n27">{"Discount Approvals"}</span>
        <span className="sc-app-shell__n28" aria-hidden="true" />
      </div>
      <div className="sc-app-shell__n29">
        <img className="sc-app-shell__n30" src="/vectors/icon-users.svg" alt="" aria-hidden="true" width={18} height={18} />
        <span className="sc-app-shell__n31">{"Customers"}</span>
        <span className="sc-app-shell__n32" aria-hidden="true" />
      </div>
      <div className="sc-app-shell__n33">
        <span className="sc-app-shell__n34">{"Insights"}</span>
      </div>
      <div className="sc-app-shell__n35">
        <img className="sc-app-shell__n36" src="/vectors/icon-chart.svg" alt="" aria-hidden="true" width={18} height={18} />
        <span className="sc-app-shell__n37">{"Reports"}</span>
        <span className="sc-app-shell__n38" aria-hidden="true" />
      </div>
      <div className="sc-app-shell__n39" />
      <div className="sc-app-shell__n40">
        <img className="sc-app-shell__n41" src="/vectors/icon-settings.svg" alt="" aria-hidden="true" width={18} height={18} />
        <span className="sc-app-shell__n42">{"Settings"}</span>
        <span className="sc-app-shell__n43" aria-hidden="true" />
      </div>
    </div>
  );
}
