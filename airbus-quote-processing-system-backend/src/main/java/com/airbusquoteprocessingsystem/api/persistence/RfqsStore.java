// agent-studio-fingerprint: 74cc7abe7103623f71f4035103112678f11d4fe3753483b990eb997cc9ed311d
package com.airbusquoteprocessingsystem.api.persistence;

import com.airbusquoteprocessingsystem.api.model.RfqsRecord;
import com.airbusquoteprocessingsystem.api.support.InMemoryStore;
import com.airbusquoteprocessingsystem.api.support.Store;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

/** The rfqs table's records for the services, kept in memory (no database selected - as the Express backend). */
@Component
public class RfqsStore implements Store {
  // registered under the resource key its sample rows (seed-data.json) and lookups (lookups.json) use
  private final Store memory = InMemoryStore.of("rfqs");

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
  public List<RfqsRecord> records(Map<String, String> filters) {
    return findAll(filters).stream().map(RfqsRecord::fromMap).toList();
  }

  /** No database here: the caller pages the whole list (null), as before. */
  public com.airbusquoteprocessingsystem.api.support.PageList<RfqsRecord> page(Map<String, String> filters, int page, int size) {
    return null;
  }

  /** One record by id ("singleton": the first). */
  public Optional<RfqsRecord> record(String id) {
    return Optional.ofNullable(findById(id)).map(RfqsRecord::fromMap);
  }

  /** A new record from the request's fields. */
  public RfqsRecord insert(Map<String, Object> data) {
    return RfqsRecord.fromMap(create(data));
  }

  /** The record updated with the request's fields, if it exists. */
  public Optional<RfqsRecord> modify(String id, Map<String, Object> data) {
    return Optional.ofNullable(update(id, data)).map(RfqsRecord::fromMap);
  }
}
