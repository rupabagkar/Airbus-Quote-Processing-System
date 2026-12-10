package com.airbusquoteprocessingsystem.api.dto;

import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import java.util.LinkedHashMap;
import java.util.Map;

/** Request body of POST /api/v1/rfqs/{rfqId}/aog-acknowledgement - generated from the API contract. */
public record RfqsPostRfqIdAogAcknowledgementRequest(
    String acknowledgedBy,

    Boolean priorityHandlingStarted
) {
  /** Fields in contract order (JSON name per record component), for error ordering. */
  public static final String[][] FIELDS = { { "acknowledgedBy", "acknowledgedBy" }, { "priorityHandlingStarted", "priorityHandlingStarted" } };

  /** What a value of the wrong JSON type is told, per field. */
  public static final Map<String, String> TYPE_PROBLEMS = Map.ofEntries(Map.entry("acknowledgedBy", "acknowledgedBy must be a string"), Map.entry("priorityHandlingStarted", "priorityHandlingStarted must be a boolean"));

  /** Each field's JSON kind, to find every wrong type in the body as sent ("number!": blank text is not a number). */
  public static final Map<String, String> KINDS = Map.ofEntries(Map.entry("acknowledgedBy", "string"), Map.entry("priorityHandlingStarted", "boolean"));

  /** The request with no body sent. */
  public static RfqsPostRfqIdAogAcknowledgementRequest empty() {
    return new RfqsPostRfqIdAogAcknowledgementRequest(null, null);
  }

  /** The fields sent, as the service's input. */
  public Map<String, Object> toMap() {
    Map<String, Object> body = new LinkedHashMap<>();
    if (acknowledgedBy != null) body.put("acknowledgedBy", acknowledgedBy);
    if (priorityHandlingStarted != null) body.put("priorityHandlingStarted", priorityHandlingStarted);
    return body;
  }
}
