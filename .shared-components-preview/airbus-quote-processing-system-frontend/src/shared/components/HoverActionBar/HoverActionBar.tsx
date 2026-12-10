import './HoverActionBar.css';
import { Icon } from '../Icon';
import { ButtonEarlier } from '../ButtonEarlier';

/**
 * Hover/Action bar — generated from Figma (component set "Hover/Action bar").
 */
export interface HoverActionBarProps {
  /** Figma: State */
  state?: "Default" | "Hover";
  className?: string;
  /** A click on it; while given, it is a button (focusable, Enter / Space). */
  onClick?: () => void;
  /** A click on its "Back" part; while given, that part is a button. */
  onBackClick?: () => void;
  /** A click on its "Release button" part; while given, that part is a button. */
  onReleaseButtonClick?: () => void;
  /** Its "Back" part is disabled: its click does nothing. */
  backDisabled?: boolean;
  /** Its "Release button" part is disabled: its click does nothing. */
  releaseButtonDisabled?: boolean;
}

export function HoverActionBar({ state = "Hover", className, onClick, onBackClick, onReleaseButtonClick, backDisabled = false, releaseButtonDisabled = false }: HoverActionBarProps) {
  return (
    <div className={["sc-hover-action-bar sc-hover-action-bar__n0", className].filter(Boolean).join(' ')} data-state={state} onClick={onClick} role={onClick ? 'button' : undefined} tabIndex={onClick ? 0 : undefined} onKeyDown={onClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); onClick(); } } : undefined}>
      <div className="sc-hover-action-bar__n1">
        <Icon name="check" size={14} className="sc-hover-action-bar__n2" />
        <span className="sc-hover-action-bar__n3">{"5 lines ready"}</span>
        <span className="sc-hover-action-bar__n4">{"·"}</span>
        <img className="sc-hover-action-bar__n5" src="/vectors/icon-lock.svg" alt="" aria-hidden="true" width={14} height={14} />
        <span className="sc-hover-action-bar__n6">{"1 line held"}</span>
      </div>
      <div className="sc-hover-action-bar__n7" />
      <span style={{ display: 'contents' }} onClick={onBackClick ? (e) => { e.stopPropagation(); if (!backDisabled) onBackClick(); } : undefined} role={onBackClick ? 'button' : undefined} tabIndex={onBackClick ? 0 : undefined} aria-disabled={backDisabled || undefined} onKeyDown={onBackClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); e.stopPropagation(); if (!backDisabled) onBackClick(); } } : undefined}>
        <ButtonEarlier iconRight={"box"} icon={"box"} showIcon={false} showIconRight={false} label={"Back"} variant={"Secondary"} state={"Default"} size={"Medium"} className="sc-hover-action-bar__n8" />
      </span>
      <span style={{ display: 'contents' }} onClick={onReleaseButtonClick ? (e) => { e.stopPropagation(); if (!releaseButtonDisabled) onReleaseButtonClick(); } : undefined} role={onReleaseButtonClick ? 'button' : undefined} tabIndex={onReleaseButtonClick ? 0 : undefined} aria-disabled={releaseButtonDisabled || undefined} onKeyDown={onReleaseButtonClick ? (e) => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); e.stopPropagation(); if (!releaseButtonDisabled) onReleaseButtonClick(); } } : undefined}>
        <ButtonEarlier iconRight={"chevron-down"} showIconRight={false} icon={"chevron-down"} showIcon={true} label={"Release 5 Lines for Quoting"} variant={"Primary"} state={"Default"} size={"Medium"} className="sc-hover-action-bar__n12" />
      </span>
    </div>
  );
}
