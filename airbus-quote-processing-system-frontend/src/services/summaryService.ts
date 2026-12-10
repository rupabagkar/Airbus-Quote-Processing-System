import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * GET /api/v1/discount-approvals/summary
 */
export async function getSummary(query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/discount-approvals/summary`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the story's response schema stands in (development only).
    console.warn('[Mock Data] getSummary: backend unavailable - serving synthetic mock data');
    return [
      {
        "pendingCount": 42,
        "oldestWaitingMinutes": 42,
        "approvedTodayCount": 42,
        "rejectedTodayCount": 42
      }
    ];
  }
}

/**
 * GET /api/v1/rfqs/{rfqId}/part-resolution/summary
 */
export async function getSummary2(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/part-resolution/summary`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getSummary2: backend unavailable - serving design sample mock data');
    return [
      {
        "rfqId": "RFQ-2026-04817",
        "totalLines": "12",
        "matchedCount": 42,
        "supersededCount": 42,
        "noMatchCount": 42
      }
    ];
  }
}

/**
 * GET /api/v1/rfqs/summary
 */
export async function getSummary3(query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/summary`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getSummary3: backend unavailable - serving design sample mock data');
    return [
      {
        "aogAwaitingCount": 42,
        "oldestAogDueInSeconds": 42,
        "openRfqCount": "RFQ-2026-04790",
        "followUpCount": 42,
        "followUpsWaitingOver2h": 42,
        "receivedTodayCount": "07:05 UTC",
        "receivedTodayMailbox": "2026-12-09",
        "receivedTodayPortal": "2 h 37 min ago"
      },
      {
        "aogAwaitingCount": 42,
        "oldestAogDueInSeconds": 42,
        "openRfqCount": "RFQ-2026-04798",
        "followUpCount": 42,
        "followUpsWaitingOver2h": 42,
        "receivedTodayCount": "07:51 UTC",
        "receivedTodayMailbox": "2026-12-09",
        "receivedTodayPortal": "1 h 51 min ago"
      },
      {
        "aogAwaitingCount": 42,
        "oldestAogDueInSeconds": 42,
        "openRfqCount": "RFQ-2026-04803",
        "followUpCount": 42,
        "followUpsWaitingOver2h": 42,
        "receivedTodayCount": "08:14 UTC",
        "receivedTodayMailbox": "2026-12-09",
        "receivedTodayPortal": "1 h 28 min ago"
      },
      {
        "aogAwaitingCount": 42,
        "oldestAogDueInSeconds": 42,
        "openRfqCount": "RFQ-2026-04806",
        "followUpCount": 42,
        "followUpsWaitingOver2h": 42,
        "receivedTodayCount": "08:47 UTC",
        "receivedTodayMailbox": "2026-12-09",
        "receivedTodayPortal": "55 min ago"
      },
      {
        "aogAwaitingCount": 42,
        "oldestAogDueInSeconds": 42,
        "openRfqCount": "RFQ-2026-04809",
        "followUpCount": 42,
        "followUpsWaitingOver2h": 42,
        "receivedTodayCount": "09:02 UTC",
        "receivedTodayMailbox": "2026-12-09",
        "receivedTodayPortal": "40 min ago"
      }
    ];
  }
}
