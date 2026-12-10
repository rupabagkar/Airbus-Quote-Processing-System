import type React from 'react';
import './ButtonEarlier.css';
import { Icon, type IconName } from '../Icon';

/**
 * Button (earlier) — generated from Figma (component set "Button (earlier)").
 */
export interface ButtonEarlierProps {
  /** Figma: Icon right#127:304 */
  iconRight?: IconName;
  /** Figma: Icon#127:152 */
  icon?: IconName;
  /** Figma: Show icon#127:76 */
  showIcon?: boolean;
  /** Figma: Show icon right#127:228 */
  showIconRight?: boolean;
  /** Figma: Label#127:0 */
  label?: string;
  /** Figma: Variant */
  variant?: "Ghost" | "Primary" | "Tonal" | "Secondary";
  /** Figma: State */
  state?: "Default" | "Disabled";
  /** Figma: Size */
  size?: "Small" | "Medium" | "Large";
  className?: string;
  onClick?: (event: React.MouseEvent<HTMLButtonElement>) => void;
}

export function ButtonEarlier({ iconRight, icon, showIcon = true, showIconRight = false, label = "Clear filters", variant = "Ghost", state = "Default", size = "Small", className, onClick }: ButtonEarlierProps) {
  return (
    <button type="button" className={["sc-button-earlier sc-button-earlier__n0", className].filter(Boolean).join(' ')} data-variant={variant} data-state={state} data-size={size} onClick={onClick}>
      {showIcon && (
        <Icon name={icon ?? (variant === "Ghost" && state === "Disabled" && size === "Small" ? "chevron-left" : variant === "Primary" && state === "Default" && size === "Medium" ? "check" : "x")} size={16} className="sc-button-earlier__n1" />
      )}
      <span className="sc-button-earlier__n2">{label}</span>
      {showIconRight && (
        <Icon name={iconRight ?? (variant === "Tonal" && state === "Default" && size === "Small" ? "chevron-right" : "chevron-down")} size={16} className="sc-button-earlier__n3" />
      )}
    </button>
  );
}
