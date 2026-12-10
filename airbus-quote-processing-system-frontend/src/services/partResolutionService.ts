import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getPartResolution(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/part-resolution`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getPartResolution: backend unavailable - serving design sample mock data');
    return [
      {
        "lineId": 42,
        "lineNumber": 42,
        "requestedPartNumber": "Sample Requestedpartnumber",
        "quotedPartNumber": "Sample Quotedpartnumber",
        "description": "Sample Description",
        "matchStatus": "✓",
        "supersededBy": "Sample Supersededby"
      }
    ];
  }
}
