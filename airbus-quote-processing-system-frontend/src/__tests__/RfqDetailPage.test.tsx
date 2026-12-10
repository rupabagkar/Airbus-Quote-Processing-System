/**
 * RfqDetailPage Component Tests
 */
import { describe, it, expect } from 'vitest';
import { renderWithProviders } from './utils/testUtils';
import RfqDetailPage from '@/pages/RfqDetailPage';

describe('RfqDetailPage', () => {
  it('renders without crashing', () => {
    const { container } = renderWithProviders(<RfqDetailPage />);
    expect(container.firstChild).not.toBeNull();
  });

  it('renders page content', () => {
    const { container } = renderWithProviders(<RfqDetailPage />);
    const visible = (container.textContent || '').trim().length + container.querySelectorAll('img,svg,input,button,select,textarea').length;
    expect(visible).toBeGreaterThan(0);
  });
});
