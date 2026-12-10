import { apiRequest } from './apiClient';

/**
 * POST /api/v1/rfqs/{rfqId}/release
 */
export async function createRelease(body: Record<string, unknown>, rfqId?: string | number) {
  return apiRequest('POST', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/release`, { body });
}
