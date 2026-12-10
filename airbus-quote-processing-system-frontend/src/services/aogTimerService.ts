import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * GET /api/v1/rfqs/{rfqId}/aog-timer
 */
export async function getAogTimer(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/aog-timer`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getAogTimer: backend unavailable - serving design sample mock data');
    return [
      {
        "rfqId": "RFQ-2026-04817",
        "timerStartedAt": "2026-12-10T16:20:51.072Z",
        "dueAt": "2026-12-10T16:20:51.072Z",
        "remainingSeconds": 42,
        "state": "Sample State",
        "acknowledgedAt": "2026-12-10T16:20:51.072Z",
        "acknowledgedBy": "Sample Acknowledgedby"
      }
    ];
  }
}
