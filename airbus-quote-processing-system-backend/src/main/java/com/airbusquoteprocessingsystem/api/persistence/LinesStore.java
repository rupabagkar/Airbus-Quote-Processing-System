// agent-studio-fingerprint: 59ec98bdfd7b11613ae7c5947050af912b04e513f461bfba78d0bae860b41e5b
package com.airbusquoteprocessingsystem.api.persistence;

import com.airbusquoteprocessingsystem.api.model.LinesRecord;
import com.airbusquoteprocessingsystem.api.support.InMemoryStore;
import com.airbusquoteprocessingsystem.api.support.Store;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

/** The lines table's records for the services, kept in memory (no database selected - as the Express backend). */
@Component
public class LinesStore implements Store {
  // registered under the resource key its sample rows (seed-data.json) and lookups (lookups.json) use
  private final Store memory = InMemoryStore.of("lines");

  @Override
  public boolean mockWhenEmpty() {
    return memory.mockWhenEmpty();
  }

  @Override
  public boolean inMemory() {
    return true;
  }

  @Override
  public List<Map<String, Object>> findAll(Map<String, String> filters) {
    return memory.findAll(filters);
  }

  @Override
  public Map<String, Object> findById(String id) {
    return memory.findById(id);
  }

  @Override
  public Map<String, Object> findByField(String field, Object value) {
    return memory.findByField(field, value);
  }

  @Override
  public Map<String, Object> create(Map<String, Object> data) {
    return memory.create(data);
  }

  @Override
  public Map<String, Object> update(String id, Map<String, Object> data) {
    return memory.update(id, data);
  }

  @Override
  public boolean delete(String id) {
    return memory.delete(id);
  }

  /** The records matching the filters, oldest first (typed). */
  public List<LinesRecord> records(Map<String, String> filters) {
    return findAll(filters).stream().map(LinesRecord::fromMap).toList();
  }

  /** No database here: the caller pages the whole list (null), as before. */
  public com.airbusquoteprocessingsystem.api.support.PageList<LinesRecord> page(Map<String, String> filters, int page, int size) {
    return null;
  }

  /** One record by id ("singleton": the first). */
  public Optional<LinesRecord> record(String id) {
    return Optional.ofNullable(findById(id)).map(LinesRecord::fromMap);
  }

  /** A new record from the request's fields. */
  public LinesRecord insert(Map<String, Object> data) {
    return LinesRecord.fromMap(create(data));
  }

  /** The record updated with the request's fields, if it exists. */
  public Optional<LinesRecord> modify(String id, Map<String, Object> data) {
    return Optional.ofNullable(update(id, data)).map(LinesRecord::fromMap);
  }
}
