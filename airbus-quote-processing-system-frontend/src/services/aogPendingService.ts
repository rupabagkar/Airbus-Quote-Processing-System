import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * GET /api/v1/rfqs/aog-pending
 */
export async function getAogPending(query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/aog-pending`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getAogPending: backend unavailable - serving design sample mock data');
    return [
      {
        "rfqId": "RFQ-20261208-00421",
        "subject": "AOG - hydraulic pump quote needed",
        "customerName": "Skyline Airways",
        "partNumber": "D23189000-5",
        "status": "Captured",
        "remainingSeconds": 72,
        "priority": "AOG",
        "aogIndicator": "Subject contains 'AOG'",
        "classification": "RFQ",
        "channel": "CustomerPortal",
        "receivedAt": "2026-12-08T08:55:03Z"
      }
    ];
  }
}
