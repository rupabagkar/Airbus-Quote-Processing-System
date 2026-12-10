// agent-studio-fingerprint: 971242b64028e50629019447de6dd9cce0c643f96c2b6be5c4dfcee865449d76
package com.airbusquoteprocessingsystem.api.model;

import com.airbusquoteprocessingsystem.api.support.ApiRecord;
import com.airbusquoteprocessingsystem.api.support.StoreValues;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * A rfqs record as the API answers it - generated from the API contracts.
 * It answers the fields it was given, in their order (as the Express backend's
 * records): a column never set is left out, one set to null is null.
 */
public final class RfqsRecord implements ApiRecord {
  private String id;
  private String partNumber;
  private String description;
  private String approvalReference;
  private Boolean approvedForFleet;
  private String lineId;
  private Number lineNumber;
  private String requestedPartNumber;
  private String quotedPartNumber;
  private String matchStatus;
  private String supersededBy;
  private String acknowledgedBy;
  private Boolean priorityHandlingStarted;
  private String rfqId;
  private String state;
  private String acknowledgedAt;
  private Boolean withinTarget;
  private String priority;
  private String aogIndicator;
  private String classification;
  private String customerName;
  private String subject;
  private String channel;
  private String receivedAt;
  private String status;
  private String warehouse;
  private String conditionCode;
  private Number availableQuantity;
  private Number leadTimeDays;
  private String priceSource;
  private String contractReference;
  private Number unitPrice;
  private String discountStatus;
  private String externalMessageId;
  private String senderEmail;
  private String body;
  private Object attachments;
  private Number attachmentCount;
  private String releasedBy;
  private Number releasedCount;
  private Number heldCount;
  private String releasedAt;
  private Number totalLines;
  private Number matchedCount;
  private Number supersededCount;
  private Number noMatchCount;
  private String timerStartedAt;
  private String dueAt;
  private Number remainingSeconds;
  private Number aogAwaitingCount;
  private Number oldestAogDueInSeconds;
  private Number openRfqCount;
  private Number followUpCount;
  private Number followUpsWaitingOver2h;
  private Number receivedTodayCount;
  private Number receivedTodayMailbox;
  private Number receivedTodayPortal;
  private Boolean readableAttachments;
  /** Fields the design shows beyond the table's columns (sample rows, response defaults). */
  private final Map<String, Object> extras = new LinkedHashMap<>();
  /** The fields set, in their order: what the record answers. */
  private final Set<String> present = new LinkedHashSet<>();

  /** A record from the store's map (unknown keys kept as extras). */
  public static RfqsRecord fromMap(Map<String, Object> map) {
    RfqsRecord record = new RfqsRecord();
    if (map != null) map.forEach(record::put);
    return record;
  }

  public String getId() {
    return id;
  }

  public String getPartNumber() {
    return partNumber;
  }

  public String getDescription() {
    return description;
  }

  public String getApprovalReference() {
    return approvalReference;
  }

  public Boolean getApprovedForFleet() {
    return approvedForFleet;
  }

  public String getLineId() {
    return lineId;
  }

  public Number getLineNumber() {
    return lineNumber;
  }

  public String getRequestedPartNumber() {
    return requestedPartNumber;
  }

  public String getQuotedPartNumber() {
    return quotedPartNumber;
  }

  public String getMatchStatus() {
    return matchStatus;
  }

  public String getSupersededBy() {
    return supersededBy;
  }

  public String getAcknowledgedBy() {
    return acknowledgedBy;
  }

  public Boolean getPriorityHandlingStarted() {
    return priorityHandlingStarted;
  }

  public String getRfqId() {
    return rfqId;
  }

  public String getState() {
    return state;
  }

  public String getAcknowledgedAt() {
    return acknowledgedAt;
  }

  public Boolean getWithinTarget() {
    return withinTarget;
  }

  public String getPriority() {
    return priority;
  }

  public String getAogIndicator() {
    return aogIndicator;
  }

  public String getClassification() {
    return classification;
  }

  public String getCustomerName() {
    return customerName;
  }

  public String getSubject() {
    return subject;
  }

  public String getChannel() {
    return channel;
  }

  public String getReceivedAt() {
    return receivedAt;
  }

  public String getStatus() {
    return status;
  }

  public String getWarehouse() {
    return warehouse;
  }

  public String getConditionCode() {
    return conditionCode;
  }

  public Number getAvailableQuantity() {
    return availableQuantity;
  }

  public Number getLeadTimeDays() {
    return leadTimeDays;
  }

  public String getPriceSource() {
    return priceSource;
  }

  public String getContractReference() {
    return contractReference;
  }

  public Number getUnitPrice() {
    return unitPrice;
  }

  public String getDiscountStatus() {
    return discountStatus;
  }

  public String getExternalMessageId() {
    return externalMessageId;
  }

  public String getSenderEmail() {
    return senderEmail;
  }

  public String getBody() {
    return body;
  }

  public Object getAttachments() {
    return attachments;
  }

  public Number getAttachmentCount() {
    return attachmentCount;
  }

  public String getReleasedBy() {
    return releasedBy;
  }

  public Number getReleasedCount() {
    return releasedCount;
  }

  public Number getHeldCount() {
    return heldCount;
  }

  public String getReleasedAt() {
    return releasedAt;
  }

  public Number getTotalLines() {
    return totalLines;
  }

  public Number getMatchedCount() {
    return matchedCount;
  }

  public Number getSupersededCount() {
    return supersededCount;
  }

  public Number getNoMatchCount() {
    return noMatchCount;
  }

  public String getTimerStartedAt() {
    return timerStartedAt;
  }

  public String getDueAt() {
    return dueAt;
  }

  public Number getRemainingSeconds() {
    return remainingSeconds;
  }

  public Number getAogAwaitingCount() {
    return aogAwaitingCount;
  }

  public Number getOldestAogDueInSeconds() {
    return oldestAogDueInSeconds;
  }

  public Number getOpenRfqCount() {
    return openRfqCount;
  }

  public Number getFollowUpCount() {
    return followUpCount;
  }

  public Number getFollowUpsWaitingOver2h() {
    return followUpsWaitingOver2h;
  }

  public Number getReceivedTodayCount() {
    return receivedTodayCount;
  }

  public Number getReceivedTodayMailbox() {
    return receivedTodayMailbox;
  }

  public Number getReceivedTodayPortal() {
    return receivedTodayPortal;
  }

  public Boolean getReadableAttachments() {
    return readableAttachments;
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
      case "partNumber" -> partNumber;
      case "description" -> description;
      case "approvalReference" -> approvalReference;
      case "approvedForFleet" -> approvedForFleet;
      case "lineId" -> lineId;
      case "lineNumber" -> lineNumber;
      case "requestedPartNumber" -> requestedPartNumber;
      case "quotedPartNumber" -> quotedPartNumber;
      case "matchStatus" -> matchStatus;
      case "supersededBy" -> supersededBy;
      case "acknowledgedBy" -> acknowledgedBy;
      case "priorityHandlingStarted" -> priorityHandlingStarted;
      case "rfqId" -> rfqId;
      case "state" -> state;
      case "acknowledgedAt" -> acknowledgedAt;
      case "withinTarget" -> withinTarget;
      case "priority" -> priority;
      case "aogIndicator" -> aogIndicator;
      case "classification" -> classification;
      case "customerName" -> customerName;
      case "subject" -> subject;
      case "channel" -> channel;
      case "receivedAt" -> receivedAt;
      case "status" -> status;
      case "warehouse" -> warehouse;
      case "conditionCode" -> conditionCode;
      case "availableQuantity" -> availableQuantity;
      case "leadTimeDays" -> leadTimeDays;
      case "priceSource" -> priceSource;
      case "contractReference" -> contractReference;
      case "unitPrice" -> unitPrice;
      case "discountStatus" -> discountStatus;
      case "externalMessageId" -> externalMessageId;
      case "senderEmail" -> senderEmail;
      case "body" -> body;
      case "attachments" -> attachments;
      case "attachmentCount" -> attachmentCount;
      case "releasedBy" -> releasedBy;
      case "releasedCount" -> releasedCount;
      case "heldCount" -> heldCount;
      case "releasedAt" -> releasedAt;
      case "totalLines" -> totalLines;
      case "matchedCount" -> matchedCount;
      case "supersededCount" -> supersededCount;
      case "noMatchCount" -> noMatchCount;
      case "timerStartedAt" -> timerStartedAt;
      case "dueAt" -> dueAt;
      case "remainingSeconds" -> remainingSeconds;
      case "aogAwaitingCount" -> aogAwaitingCount;
      case "oldestAogDueInSeconds" -> oldestAogDueInSeconds;
      case "openRfqCount" -> openRfqCount;
      case "followUpCount" -> followUpCount;
      case "followUpsWaitingOver2h" -> followUpsWaitingOver2h;
      case "receivedTodayCount" -> receivedTodayCount;
      case "receivedTodayMailbox" -> receivedTodayMailbox;
      case "receivedTodayPortal" -> receivedTodayPortal;
      case "readableAttachments" -> readableAttachments;
      default -> extras.get(key);
    };
  }

  /** Sets a field by its JSON name: the typed field when the table has it, else an extra. */
  @Override
  public void put(String key, Object value) {
    present.add(key);
    switch (key) {
      case "id" -> id = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "partNumber" -> partNumber = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "description" -> description = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "approvalReference" -> approvalReference = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "approvedForFleet" -> approvedForFleet = value == null ? null : StoreValues.bool(value);
      case "lineId" -> lineId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "lineNumber" -> lineNumber = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "requestedPartNumber" -> requestedPartNumber = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "quotedPartNumber" -> quotedPartNumber = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "matchStatus" -> matchStatus = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "supersededBy" -> supersededBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "acknowledgedBy" -> acknowledgedBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "priorityHandlingStarted" -> priorityHandlingStarted = value == null ? null : StoreValues.bool(value);
      case "rfqId" -> rfqId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "state" -> state = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "acknowledgedAt" -> acknowledgedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "withinTarget" -> withinTarget = value == null ? null : StoreValues.bool(value);
      case "priority" -> priority = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "aogIndicator" -> aogIndicator = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "classification" -> classification = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "customerName" -> customerName = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "subject" -> subject = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "channel" -> channel = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "receivedAt" -> receivedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "status" -> status = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "warehouse" -> warehouse = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "conditionCode" -> conditionCode = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "availableQuantity" -> availableQuantity = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "leadTimeDays" -> leadTimeDays = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "priceSource" -> priceSource = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "contractReference" -> contractReference = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "unitPrice" -> unitPrice = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "discountStatus" -> discountStatus = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "externalMessageId" -> externalMessageId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "senderEmail" -> senderEmail = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "body" -> body = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "attachments" -> attachments = value;
      case "attachmentCount" -> attachmentCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "releasedBy" -> releasedBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "releasedCount" -> releasedCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "heldCount" -> heldCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "releasedAt" -> releasedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "totalLines" -> totalLines = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "matchedCount" -> matchedCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "supersededCount" -> supersededCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "noMatchCount" -> noMatchCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "timerStartedAt" -> timerStartedAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "dueAt" -> dueAt = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "remainingSeconds" -> remainingSeconds = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "aogAwaitingCount" -> aogAwaitingCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "oldestAogDueInSeconds" -> oldestAogDueInSeconds = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "openRfqCount" -> openRfqCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "followUpCount" -> followUpCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "followUpsWaitingOver2h" -> followUpsWaitingOver2h = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "receivedTodayCount" -> receivedTodayCount = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "receivedTodayMailbox" -> receivedTodayMailbox = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "receivedTodayPortal" -> receivedTodayPortal = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "readableAttachments" -> readableAttachments = value == null ? null : StoreValues.bool(value);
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
