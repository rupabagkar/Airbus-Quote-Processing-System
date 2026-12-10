package com.airbusquoteprocessingsystem.api.dto;

import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashMap;
import java.util.Map;

/** Request body of PUT /api/v1/rfqs/{rfqId}/lines/{lineId} - generated from the API contract. */
public record RfqsPutRfqIdLinesLineIdRequest(
    @NotNull(message = "Part Number is required")
    @Size(min = 1, message = "Part Number is not allowed to be empty", payload = RequestValidation.Base.class)
    @Size(max = 40, message = "Part Number length must be less than or equal to 40 characters long")
    String partNumber,

    @NotNull(message = "Quantity is required")
    Number quantity,

    String reviewStatus
) {
  /** Fields in contract order (JSON name per record component), for error ordering. */
  public static final String[][] FIELDS = { { "partNumber", "partNumber" }, { "quantity", "quantity" }, { "reviewStatus", "reviewStatus" } };

  /** What a value of the wrong JSON type is told, per field. */
  public static final Map<String, String> TYPE_PROBLEMS = Map.ofEntries(Map.entry("partNumber", "Part Number must be a string"), Map.entry("quantity", "Quantity must be a number"), Map.entry("reviewStatus", "reviewStatus must be a string"));

  /** Each field's JSON kind, to find every wrong type in the body as sent ("number!": blank text is not a number). */
  public static final Map<String, String> KINDS = Map.ofEntries(Map.entry("partNumber", "string"), Map.entry("quantity", "number!"), Map.entry("reviewStatus", "string"));

  /** The request with no body sent. */
  public static RfqsPutRfqIdLinesLineIdRequest empty() {
    return new RfqsPutRfqIdLinesLineIdRequest(null, null, null);
  }

  /** The fields sent, as the service's input. */
  public Map<String, Object> toMap() {
    Map<String, Object> body = new LinkedHashMap<>();
    if (partNumber != null) body.put("partNumber", partNumber);
    if (quantity != null) body.put("quantity", RequestValidation.number(quantity));
    if (reviewStatus != null) body.put("reviewStatus", reviewStatus);
    return body;
  }
}
