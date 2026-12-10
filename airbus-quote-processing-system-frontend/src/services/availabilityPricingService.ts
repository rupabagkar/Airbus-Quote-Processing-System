import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getAvailabilityPricing(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}/availability-pricing`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getAvailabilityPricing: backend unavailable - serving design sample mock data');
    return [
      {
        "lineId": 42,
        "lineNumber": 42,
        "quotedPartNumber": "Sample Quotedpartnumber",
        "warehouse": "Sample Warehouse",
        "conditionCode": "Sample Conditioncode",
        "availableQuantity": 42,
        "leadTimeDays": 42,
        "priceSource": "All",
        "contractReference": "Sample Contractreference",
        "unitPrice": 42,
        "discountStatus": "Active"
      }
    ];
  }
}
