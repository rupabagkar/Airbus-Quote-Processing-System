// agent-studio-fingerprint: cbfddf6a528f6fc0a5c5fcadeed84c735f29dda77e2b22df1ffa9b8dfd99e9d0
package com.airbusquoteprocessingsystem.api.model;

import com.airbusquoteprocessingsystem.api.support.ApiRecord;
import com.airbusquoteprocessingsystem.api.support.StoreValues;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * A lines record as the API answers it - generated from the API contracts.
 * It answers the fields it was given, in their order (as the Express backend's
 * records): a column never set is left out, one set to null is null.
 */
public final class LinesRecord implements ApiRecord {
  private String id;
  private String lineId;
  private Number lineNumber;
  private String partNumber;
  private Number quantity;
  private Number confidenceScore;
  private String reviewStatus;
  private String updatedBy;
  private String rfqId;
  /** Fields the design shows beyond the table's columns (sample rows, response defaults). */
  private final Map<String, Object> extras = new LinkedHashMap<>();
  /** The fields set, in their order: what the record answers. */
  private final Set<String> present = new LinkedHashSet<>();

  /** A record from the store's map (unknown keys kept as extras). */
  public static LinesRecord fromMap(Map<String, Object> map) {
    LinesRecord record = new LinesRecord();
    if (map != null) map.forEach(record::put);
    return record;
  }

  public String getId() {
    return id;
  }

  public String getLineId() {
    return lineId;
  }

  public Number getLineNumber() {
    return lineNumber;
  }

  public String getPartNumber() {
    return partNumber;
  }

  public Number getQuantity() {
    return quantity;
  }

  public Number getConfidenceScore() {
    return confidenceScore;
  }

  public String getReviewStatus() {
    return reviewStatus;
  }

  public String getUpdatedBy() {
    return updatedBy;
  }

  public String getRfqId() {
    return rfqId;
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
      case "lineId" -> lineId;
      case "lineNumber" -> lineNumber;
      case "partNumber" -> partNumber;
      case "quantity" -> quantity;
      case "confidenceScore" -> confidenceScore;
      case "reviewStatus" -> reviewStatus;
      case "updatedBy" -> updatedBy;
      case "rfqId" -> rfqId;
      default -> extras.get(key);
    };
  }

  /** Sets a field by its JSON name: the typed field when the table has it, else an extra. */
  @Override
  public void put(String key, Object value) {
    present.add(key);
    switch (key) {
      case "id" -> id = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "lineId" -> lineId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "lineNumber" -> lineNumber = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "partNumber" -> partNumber = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "quantity" -> quantity = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "confidenceScore" -> confidenceScore = value instanceof Number n ? n : (Number) StoreValues.readNumber(StoreValues.number(value));
      case "reviewStatus" -> reviewStatus = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "updatedBy" -> updatedBy = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
      case "rfqId" -> rfqId = value == null ? null : (value instanceof String s ? s : String.valueOf(value));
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
