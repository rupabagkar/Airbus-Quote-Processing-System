import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getDiscountApproval(query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/discount-approvals`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getDiscountApproval: backend unavailable - serving design sample mock data');
    return [
      {
        "approvalId": "APP-0001",
        "rfqId": "RFQ-2026-04817",
        "lineId": "LIN-0001",
        "customerName": "Lufthansa Technik AG",
        "partNumber": "D5328301000000",
        "contractDiscountPercent": "12.0%",
        "discountPercent": "+6.5 pts",
        "requestedBy": "Jonas Becker",
        "requestedAt": "2026-12-09T07:42:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0002",
        "rfqId": "RFQ-2026-04821",
        "lineId": "LIN-0002",
        "customerName": "Air France Industries",
        "partNumber": "S3300-7A",
        "contractDiscountPercent": "8.0%",
        "discountPercent": "+4.0 pts",
        "requestedBy": "Priya Nair",
        "requestedAt": "2026-12-09T08:05:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0003",
        "rfqId": "RFQ-2026-04823",
        "lineId": "LIN-0003",
        "customerName": "easyJet Engineering",
        "partNumber": "A2721100100",
        "contractDiscountPercent": "10.0%",
        "discountPercent": "+5.0 pts",
        "requestedBy": "Lukas Vogel",
        "requestedAt": "2026-12-09T08:31:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0004",
        "rfqId": "RFQ-2026-04826",
        "lineId": "LIN-0004",
        "customerName": "Qatar Airways Engineering",
        "partNumber": "D2347001000200",
        "contractDiscountPercent": "5.0%",
        "discountPercent": "+4.5 pts",
        "requestedBy": "Jonas Becker",
        "requestedAt": "2026-12-09T09:14:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0005",
        "rfqId": "RFQ-2026-04830",
        "lineId": "LIN-0005",
        "customerName": "Iberia Maintenance",
        "partNumber": "F5231066000000",
        "contractDiscountPercent": "15.0%",
        "discountPercent": "+5.0 pts",
        "requestedBy": "Priya Nair",
        "requestedAt": "2026-12-09T09:58:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0006",
        "rfqId": "RFQ-2026-04834",
        "lineId": "LIN-0006",
        "customerName": "SAS Technical Operations",
        "partNumber": "NSA5050-3",
        "contractDiscountPercent": "7.5%",
        "discountPercent": "+3.5 pts",
        "requestedBy": "Lukas Vogel",
        "requestedAt": "2026-12-09T10:20:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0007",
        "rfqId": "RFQ-2026-04839",
        "lineId": "LIN-0007",
        "customerName": "Lufthansa Technik AG",
        "partNumber": "ABS0604-4",
        "contractDiscountPercent": "6.0%",
        "discountPercent": "+4.0 pts",
        "requestedBy": "Jonas Becker",
        "requestedAt": "2026-12-09T10:47:00",
        "status": "Pending"
      },
      {
        "approvalId": "APP-0008",
        "rfqId": "RFQ-2026-04840",
        "lineId": "LIN-0008",
        "customerName": "Lufthansa Technik AG",
        "partNumber": "D5328301000000",
        "contractDiscountPercent": "12.0%",
        "discountPercent": "+6.5 pts",
        "requestedBy": "Jonas Becker",
        "requestedAt": "2026-12-09T07:42:00",
        "status": "Approved"
      },
      {
        "approvalId": "APP-0009",
        "rfqId": "RFQ-2026-04841",
        "lineId": "LIN-0009",
        "customerName": "Lufthansa Technik AG",
        "partNumber": "D5328301000000",
        "contractDiscountPercent": "12.0%",
        "discountPercent": "+6.5 pts",
        "requestedBy": "Jonas Becker",
        "requestedAt": "2026-12-09T07:42:00",
        "status": "Rejected"
      }
    ];
  }
}
