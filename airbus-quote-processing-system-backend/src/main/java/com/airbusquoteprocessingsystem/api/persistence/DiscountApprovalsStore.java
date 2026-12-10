// agent-studio-fingerprint: 262430677d3298381faa34b841c0e0e13f3acc4cf8f5b3605c09a4057c847780
package com.airbusquoteprocessingsystem.api.persistence;

import com.airbusquoteprocessingsystem.api.model.DiscountApprovalsRecord;
import com.airbusquoteprocessingsystem.api.support.InMemoryStore;
import com.airbusquoteprocessingsystem.api.support.Store;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Component;

/** The discount_approvals table's records for the services, kept in memory (no database selected - as the Express backend). */
@Component
public class DiscountApprovalsStore implements Store {
  // registered under the resource key its sample rows (seed-data.json) and lookups (lookups.json) use
  private final Store memory = InMemoryStore.of("discount-approvals");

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
  public List<DiscountApprovalsRecord> records(Map<String, String> filters) {
    return findAll(filters).stream().map(DiscountApprovalsRecord::fromMap).toList();
  }

  /** No database here: the caller pages the whole list (null), as before. */
  public com.airbusquoteprocessingsystem.api.support.PageList<DiscountApprovalsRecord> page(Map<String, String> filters, int page, int size) {
    return null;
  }

  /** One record by id ("singleton": the first). */
  public Optional<DiscountApprovalsRecord> record(String id) {
    return Optional.ofNullable(findById(id)).map(DiscountApprovalsRecord::fromMap);
  }

  /** A new record from the request's fields. */
  public DiscountApprovalsRecord insert(Map<String, Object> data) {
    return DiscountApprovalsRecord.fromMap(create(data));
  }

  /** The record updated with the request's fields, if it exists. */
  public Optional<DiscountApprovalsRecord> modify(String id, Map<String, Object> data) {
    return Optional.ofNullable(update(id, data)).map(DiscountApprovalsRecord::fromMap);
  }
}
