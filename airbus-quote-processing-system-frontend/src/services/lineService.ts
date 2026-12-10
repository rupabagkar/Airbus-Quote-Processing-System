import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getLine(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/lines`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getLine: backend unavailable - serving design sample mock data');
    return [
      {
        "lineId": 42,
        "lineNumber": 42,
        "partNumber": "Sample Partnumber",
        "quantity": 42,
        "confidenceScore": 42,
        "reviewStatus": "All"
      }
    ];
  }
}

/**
 * Derived from acceptance criteria
 */
export async function updateLine(body: Record<string, unknown>, rfqId?: string | number, lineId?: string | number) {
  return apiRequest('PUT', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/lines/${encodeURIComponent(String(lineId ?? ''))}`, { body });
}
