import type React from 'react';
import './IconButtonEarlier.css';
import { Icon, type IconName } from '../Icon';

/**
 * Icon button (earlier) — generated from Figma (component set "Icon button (earlier)").
 */
export interface IconButtonEarlierProps {
  /** Figma: Icon#127:380 */
  icon?: IconName;
  /** Figma: Variant */
  variant?: "Secondary" | "Ghost";
  /** Figma: State */
  state?: "Disabled" | "Default";
  /** Figma: Size */
  size?: "Small" | "Medium";
  className?: string;
  onClick?: (event: React.MouseEvent<HTMLButtonElement>) => void;
}

export function IconButtonEarlier({ icon, variant = "Secondary", state = "Disabled", size = "Small", className, onClick }: IconButtonEarlierProps) {
  return (
    <button type="button" className={["sc-icon-button-earlier sc-icon-button-earlier__n0", className].filter(Boolean).join(' ')} data-variant={variant} data-state={state} data-size={size} onClick={onClick}>
      <Icon name={icon ?? (variant === "Secondary" && state === "Default" && size === "Small" ? "chevron-right" : variant === "Ghost" && state === "Default" && size === "Medium" ? "box" : "chevron-left")} size={16} className="sc-icon-button-earlier__n1" />
    </button>
  );
}
