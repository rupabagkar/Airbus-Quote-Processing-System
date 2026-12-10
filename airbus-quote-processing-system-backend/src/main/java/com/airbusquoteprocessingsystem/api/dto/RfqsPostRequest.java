package com.airbusquoteprocessingsystem.api.dto;

import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import jakarta.validation.constraints.Email;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Request body of POST /api/v1/rfqs - generated from the API contract. */
public record RfqsPostRequest(
    String channel,

    String externalMessageId,

    String receivedAt,

    @Email(regexp = "|[^@\\s]+@[^@\\s]+\\.[^@\\s]+", message = "senderEmail must be a valid email")
    String senderEmail,

    String subject,

    String body,

    List<Object> attachments
) {
  /** Fields in contract order (JSON name per record component), for error ordering. */
  public static final String[][] FIELDS = { { "channel", "channel" }, { "externalMessageId", "externalMessageId" }, { "receivedAt", "receivedAt" }, { "senderEmail", "senderEmail" }, { "subject", "subject" }, { "body", "body" }, { "attachments", "attachments" } };

  /** What a value of the wrong JSON type is told, per field. */
  public static final Map<String, String> TYPE_PROBLEMS = Map.ofEntries(Map.entry("channel", "channel must be a string"), Map.entry("externalMessageId", "externalMessageId must be a string"), Map.entry("receivedAt", "receivedAt must be a string"), Map.entry("senderEmail", "senderEmail must be a string"), Map.entry("subject", "subject must be a string"), Map.entry("body", "body must be a string"), Map.entry("attachments", "attachments must be an array"));

  /** Each field's JSON kind, to find every wrong type in the body as sent ("number!": blank text is not a number). */
  public static final Map<String, String> KINDS = Map.ofEntries(Map.entry("channel", "string"), Map.entry("externalMessageId", "string"), Map.entry("receivedAt", "string"), Map.entry("senderEmail", "email"), Map.entry("subject", "string"), Map.entry("body", "string"), Map.entry("attachments", "array"));

  /** The request with no body sent. */
  public static RfqsPostRequest empty() {
    return new RfqsPostRequest(null, null, null, null, null, null, null);
  }

  /** The fields sent, as the service's input. */
  public Map<String, Object> toMap() {
    Map<String, Object> body = new LinkedHashMap<>();
    if (channel != null) body.put("channel", channel);
    if (externalMessageId != null) body.put("externalMessageId", externalMessageId);
    if (receivedAt != null) body.put("receivedAt", receivedAt);
    if (senderEmail != null) body.put("senderEmail", senderEmail);
    if (subject != null) body.put("subject", subject);
    if (body != null) body.put("body", body);
    if (attachments != null) body.put("attachments", attachments);
    return body;
  }
}
