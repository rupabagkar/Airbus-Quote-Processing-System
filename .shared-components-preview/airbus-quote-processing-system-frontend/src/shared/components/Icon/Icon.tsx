import type React from 'react';
import './Icon.css';

/** Icons exported from the Figma icon components (public/icons/<name>.svg). */
export type IconName = 'alert' | 'arrow-down' | 'bell' | 'box' | 'check' | 'chevron-down' | 'chevron-left' | 'chevron-right' | 'clock' | 'file' | 'globe' | 'inbox' | 'info' | 'layers' | 'list' | 'mail' | 'refresh' | 'search' | 'tag' | 'x';

export interface IconProps {
  name: IconName;
  size?: number;
  /** Accessible name; decorative (hidden from assistive technology) when omitted. */
  title?: string;
  className?: string;
}

export function Icon({ name, size = 16, title, className }: IconProps) {
  const style = { '--sc-icon': `url(/icons/${name}.svg)`, width: size, height: size } as React.CSSProperties;
  return (
    <span
      className={['sc-icon', className].filter(Boolean).join(' ')}
      style={style}
      role={title ? 'img' : undefined}
      aria-label={title}
      aria-hidden={title ? undefined : true}
    />
  );
}
