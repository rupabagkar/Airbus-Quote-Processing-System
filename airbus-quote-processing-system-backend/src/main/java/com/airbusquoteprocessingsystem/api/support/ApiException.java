// agent-studio-fingerprint: b415489eb35f4e7b6128ebd25c597c48dbe78f4809e40fd6a1336fb541da4b48
package com.airbusquoteprocessingsystem.api.support;

/** A failed request: its HTTP status and message, answered as { success: false, error, message }. */
public class ApiException extends RuntimeException {
  private final int status;
  private final String error;

  public ApiException(int status, String error, String message) {
    super(message);
    this.status = status;
    this.error = error;
  }

  /** "<Resource> not found" - 404. */
  public static ApiException notFound(String message) {
    return new ApiException(404, message, message);
  }

  /** A request the engine answers with no message of its own - 400 Bad Request. */
  public static ApiException badRequest() {
    return new ApiException(400, "Bad Request", "Bad Request");
  }

  public int status() {
    return status;
  }

  public String error() {
    return error;
  }
}
