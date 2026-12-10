import { apiRequest } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function createDecision(body: Record<string, unknown>, approvalId?: string | number) {
  return apiRequest('POST', `/api/v1/discount-approvals/${encodeURIComponent(String(approvalId ?? ''))}/decision`, { body });
}
