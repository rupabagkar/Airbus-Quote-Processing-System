import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getAlternate(rfqId?: string | number, lineId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/lines/${encodeURIComponent(String(lineId ?? ''))}/alternates`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getAlternate: backend unavailable - serving design sample mock data');
    return [
      {
        "partNumber": "3291238-5",
        "description": "Valve, Pressure Regulating, Bleed Air (Mod B)",
        "approvalReference": "Airbus SB A320-36-1078",
        "approvedForFleet": true
      }
    ];
  }
}
