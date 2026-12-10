package com.airbusquoteprocessingsystem.api.dto;

import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import java.util.LinkedHashMap;
import java.util.Map;

/** Request body of POST /api/v1/rfqs/{rfqId}/release - generated from the API contract. */
public record RfqsPostRfqIdReleaseRequest(
    String releasedBy
) {
  /** Fields in contract order (JSON name per record component), for error ordering. */
  public static final String[][] FIELDS = { { "releasedBy", "releasedBy" } };

  /** What a value of the wrong JSON type is told, per field. */
  public static final Map<String, String> TYPE_PROBLEMS = Map.ofEntries(Map.entry("releasedBy", "releasedBy must be a string"));

  /** Each field's JSON kind, to find every wrong type in the body as sent ("number!": blank text is not a number). */
  public static final Map<String, String> KINDS = Map.ofEntries(Map.entry("releasedBy", "string"));

  /** The request with no body sent. */
  public static RfqsPostRfqIdReleaseRequest empty() {
    return new RfqsPostRfqIdReleaseRequest(null);
  }

  /** The fields sent, as the service's input. */
  public Map<String, Object> toMap() {
    Map<String, Object> body = new LinkedHashMap<>();
    if (releasedBy != null) body.put("releasedBy", releasedBy);
    return body;
  }
}
