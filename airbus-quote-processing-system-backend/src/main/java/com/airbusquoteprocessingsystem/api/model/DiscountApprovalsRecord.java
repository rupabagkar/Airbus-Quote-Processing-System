// agent-studio-fingerprint: f33569d5831360b7addcbbe137a9694064ef00afc3fae25512896a97a54c8c65
package com.airbusquoteprocessingsystem.api.model;

import com.airbusquoteprocessingsystem.api.support.ApiRecord;
import com.airbusquoteprocessingsystem.api.support.StoreValues;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * A discount_approvals record as the API answers it - generated from the API contracts.
 * It answers the fields it was given, in their order (as the Express backend's
 * records): a column never set is left out, one set to null is null.
 */
public final class DiscountApprovalsRecord implements ApiRecord {
  private String id;
  private String approvalId;
  private String rfqId;
  private String lineId;
  private String customerName;
  private String partNumber;
  private Number contractDiscountPercent;
  private Number discountPercent;
  private String requestedBy;
  private String requestedAt;
  private String status;
  private String decision;
  private String comment;
  private String decidedBy;
  private String decidedAt;
  private Boolean lineReleased;
  private Number pendingCount;
  private Number oldestWaitingMinutes;
  private Number approvedTodayCount;
  private Number rejectedTodayCount;
  /** Fields the design shows beyond the table's columns (sample rows, response defaults). */
  private final Map<String, Object> extras = new LinkedHashMap<>();
  /** The fields set, in their order: what the record answers. */
  private final Set<String> present = new LinkedHashSet<>();

  /** A record from the store's map (unknown keys kept as extras). */
  public static DiscountApprovalsRecord fromMap(Map<String, Object> map) {
    DiscountApprovalsRecord record = new DiscountApprovalsRecord();
    if (map != null) map.forEach(record::put);
    return record;
  }

  public String getId() {
    return id;
  }

  public String getApprovalId() {
    return approvalId;
  }

  public String getRfqId() {
    return rfqId;
  }

  public String getLineId() {
    return lineId;
  }

  public String getCustomerName() {
    return customerName;
  }

  public String getPartNumber() {
    return partNumber;
  }

  public Number getContractDiscountPercent() {
    return contractDiscountPercent;
  }

  public Number getDiscountPercent() {
    return discountPercent;
  }

  public String getRequestedBy() {
    return requestedBy;
  }

  public String getRequestedAt() {
    return requestedAt;
  }

  public String getStatus() {
    return status;
  }

  public String getDecision() {
    return decision;
  }

  public String getComment() {
    return comment;
  }

  public String getDecidedBy() {
    return decidedBy;
  }

  public String getDecidedAt() {
    return decidedAt;
  }

  public Boolean getLineReleased() {
    return lineReleased;
  }

  public Number getPendingCount() {
    return pendingCount;
  }

  public Number getOldestWaitingMinutes() {
    return oldestWaitingMinutes;
  }

  public Number getApprovedTodayCount() {
    return approvedTodayCount;
  }

  public Number getRejectedTodayCount() {
    return rejectedTodayCount;
  }

  public Map<String, Object> getExtras() {
    return extras;
  }

  /** Does the record carry this field (set, even to null)? */
  @Override
  public boolean has(String key) {
    return present.contains(key);
  }

  /** The value of a field by its JSON name (for filters and design defaults). */
  @Override
  public Object value(String key) {
    return switch (key) {
      case "id" -> id;
      case "approvalId" -> approvalId;
      case "rfqId" -> rfqId;
      case "lineId" -> lineId;
      case "customerName" -> customerName;
      case "partNumber" -> partNumber;
      case "contractDiscountPercent" -> contractDiscountPercent;
      case "discountPercent" -> discountPercent;
      case "requestedBy" -> requestedBy;
      case "requestedAt" -> requestedAt;
      case "status" -> status;
      case "decision" -> decision;
      case "comment" -> comment;
      case "decidedBy" -> decidedBy;
      case "decidedAt" -> decidedAt;
      case "lineReleased" -> lineReleased;
      case "pendingCount" -> pendingCount;
      case "oldestWaitingMinutes" -> oldestWaitingMinutes;
      case "approvedTodayCount" -> approvedTodayCount;
      case "rejectedTodayCount" -> rejectedTodayCount;
      default -> extras.get(key);
    };
  }

  /** Sets a field by its JSON name: the typed field when the table has it, else an extra. */
  @Override
  public void put(String key, Object value) {
    present.add(key);
    switch (key) {
      case "id" -> id = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "approvalId" -> approvalId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "rfqId" -> rfqId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "lineId" -> lineId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "customerName" -> customerName = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "partNumber" -> partNumber = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "contractDiscountPercent" -> contractDiscountPercent = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "discountPercent" -> discountPercent = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "requestedBy" -> requestedBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "requestedAt" -> requestedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "status" -> status = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "decision" -> decision = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "comment" -> comment = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "decidedBy" -> decidedBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "decidedAt" -> decidedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "lineReleased" -> lineReleased = value == null ? null : StoreValues.bool(value);
      case "pendingCount" -> pendingCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "oldestWaitingMinutes" -> oldestWaitingMinutes = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "approvedTodayCount" -> approvedTodayCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "rejectedTodayCount" -> rejectedTodayCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      default -> extras.put(key, value);
    }
  }

  /** The record as the API answers it: the fields set, in their order (also for the query filters). */
  @JsonValue
  public Map<String, Object> toMap() {
    Map<String, Object> map = new LinkedHashMap<>();
    for (String key : present) map.put(key, value(key));
    return map;
  }
}
