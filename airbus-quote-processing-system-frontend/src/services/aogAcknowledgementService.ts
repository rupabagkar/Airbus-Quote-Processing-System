import { apiRequest } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function createAogAcknowledgement(body: Record<string, unknown>, rfqId?: string | number) {
  return apiRequest('POST', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/aog-acknowledgement`, { body });
}
