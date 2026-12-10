// agent-studio-fingerprint: 5fe05c4ac6e6065f84e6097733b0cfdece2bc11d9c7fd7bee6a50be38072a25b
package com.airbusquoteprocessingsystem.api.support;

/** A record the API answers, by JSON field name (the response-field rules work on any record). */
public interface ApiRecord {
  boolean has(String key);

  Object value(String key);

  void put(String key, Object value);
}
