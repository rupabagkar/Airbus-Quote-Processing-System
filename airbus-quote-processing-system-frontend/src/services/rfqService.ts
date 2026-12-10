import { apiRequest, isDevelopment } from './apiClient';
import type { QueryParams } from './apiClient';

/**
 * Derived from acceptance criteria
 */
export async function getRfq(query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getRfq: backend unavailable - serving design sample mock data');
    return [
      {
        "rfqId": "RFQ-2026-04790",
        "priority": "Routine",
        "aogIndicator": "Subject contains 'AOG'",
        "classification": "RFQ",
        "customerName": "Qatar Airways Technics",
        "subject": "RFQ: seals and O-rings kit, A350 fleet",
        "channel": "Mailbox",
        "receivedAt": "07:05 UTC",
        "status": "In Progress"
      },
      {
        "rfqId": "RFQ-2026-04798",
        "priority": "Routine",
        "aogIndicator": null,
        "classification": "Follow-up",
        "customerName": "Iberia Maintenance",
        "subject": "Quote request – cabin lighting units (12 pcs)",
        "channel": "CustomerPortal",
        "receivedAt": "07:51 UTC",
        "status": "New"
      },
      {
        "rfqId": "RFQ-2026-04803",
        "priority": "Routine",
        "aogIndicator": "",
        "classification": "Non-RFQ",
        "customerName": "SAS Technical Services",
        "subject": "Price & availability: P/N 201587001, 201587002",
        "channel": "Mailbox",
        "receivedAt": "08:14 UTC",
        "status": "Needs Review"
      },
      {
        "rfqId": "RFQ-2026-04806",
        "priority": "Routine",
        "aogIndicator": "",
        "classification": "RFQ",
        "customerName": "Swiss AviationTraining",
        "subject": "A220 spares – quarterly stock replenishment",
        "channel": "CustomerPortal",
        "receivedAt": "08:47 UTC",
        "status": "Held"
      },
      {
        "rfqId": "RFQ-2026-04809",
        "priority": "Routine",
        "aogIndicator": "",
        "classification": "Follow-up",
        "customerName": "Wizz Air Technical",
        "subject": "RFQ wheel and tyre assemblies",
        "channel": "Mailbox",
        "receivedAt": "09:02 UTC",
        "status": "New"
      },
      {
        "rfqId": "RFQ-20261208-00421",
        "priority": "AOG",
        "aogIndicator": "Subject contains 'AOG'",
        "classification": "RFQ",
        "customerName": "Skyline Airways",
        "subject": "AOG - hydraulic pump quote needed",
        "channel": "CustomerPortal",
        "receivedAt": "2026-12-08T08:55:03Z",
        "status": "Captured"
      }
    ];
  }
}

/**
 * Derived from acceptance criteria
 */
export async function createRfq(body: Record<string, unknown>) {
  return apiRequest('POST', `/api/v1/rfqs`, { body });
}

/**
 * GET /api/v1/rfqs/{rfqId}
 */
export async function getRfqById(rfqId?: string | number, query?: QueryParams) {
  try {
    return await apiRequest('GET', `/api/v1/rfqs/${encodeURIComponent(String(rfqId ?? ''))}`, { query });
  } catch (err) {
    if (!isDevelopment() || (err as { answered?: boolean } | null)?.answered) throw err;
    // No backend reachable - the design's sample data stands in (development only).
    console.warn('[Mock Data] getRfqById: backend unavailable - serving design sample mock data');
    return [
      {
        "rfqId": "RFQ-2026-04817",
        "channel": "Shared mailbox (rfq@satair.com)",
        "receivedAt": "09 Dec 2026, 10:14 CET",
        "senderEmail": "Sample Senderemail",
        "subject": "AOG – D-AIZQ A320 – urgent quote request",
        "body": "Sample Body",
        "status": "New – Captured",
        "readableAttachments": true,
        "attachments": "Sample Attachments"
      }
    ];
  }
}
