import type React from 'react';
import './IconButton.css';
import { Icon } from '../Icon';

/**
 * Icon button — generated from Figma (component set "Icon button").
 */
export interface IconButtonProps {
  /** Figma: Variant */
  variant?: "Secondary";
  /** Figma: State */
  state?: "Default";
  /** Figma: Size */
  size?: "Small";
  className?: string;
  onClick?: (event: React.MouseEvent<HTMLButtonElement>) => void;
}

export function IconButton({ variant = "Secondary", state = "Default", size = "Small", className, onClick }: IconButtonProps) {
  return (
    <button type="button" className={["sc-icon-button sc-icon-button__n0", className].filter(Boolean).join(' ')} data-variant={variant} data-state={state} data-size={size} onClick={onClick}>
      <Icon name="refresh" size={16} className="sc-icon-button__n1" />
    </button>
  );
}
