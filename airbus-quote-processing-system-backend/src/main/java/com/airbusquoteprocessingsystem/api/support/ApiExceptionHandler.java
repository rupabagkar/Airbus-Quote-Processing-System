// agent-studio-fingerprint: fe93d94d989436ec22f00ea4def6202dbc39071a497b908246675b8daa447899
package com.airbusquoteprocessingsystem.api.support;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** ApiException answers - the body and status the engine's respond() gives a failed result. */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ApiExceptionHandler {
  @ExceptionHandler(ApiException.class)
  public ResponseEntity<Object> failed(ApiException e) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("success", false);
    body.put("error", e.error());
    body.put("message", e.getMessage());
    return ResponseEntity.status(HttpStatus.valueOf(e.status())).body(body);
  }
}
