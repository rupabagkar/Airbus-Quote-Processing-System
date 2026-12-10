package com.airbusquoteprocessingsystem.api.service;

import com.airbusquoteprocessingsystem.api.persistence.LinesStore;
import com.airbusquoteprocessingsystem.api.persistence.RfqsStore;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** Business logic for /api/rfqs - generated from the API contracts. */
@Service
public class RfqsService {
  private static final Logger LOG = LoggerFactory.getLogger(RfqsService.class);
  private final RfqsStore rfqsStore;
  private final LinesStore linesStore;

  public RfqsService(RfqsStore rfqsStore, LinesStore linesStore) {
    this.rfqsStore = rfqsStore;
    this.linesStore = linesStore;
  }

  public Map<String, Object> getRfqIdLinesLineIdAlternates(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    if (id == null || (rfqsStore.findById(id) == null && rfqsStore.findByField("rfqId", id) == null)) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdLinesLineIdAlternates.answer"));
    if (params != null) for (Map.Entry<String, String> p : params.entrySet()) if (data.containsKey(p.getKey())) data.put(p.getKey(), p.getValue());
    if (data.get("alternates") instanceof List<?>) data.put("alternates", ApiSupport.filterByQuery(ApiSupport.list(data.get("alternates")), ApiSupport.queryKeys(query), query));
    return data;
  }

  public Map<String, Object> getRfqIdPartResolution(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    if (id == null || (rfqsStore.findById(id) == null && rfqsStore.findByField("rfqId", id) == null)) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdPartResolution.answer"));
    if (params != null) for (Map.Entry<String, String> p : params.entrySet()) if (data.containsKey(p.getKey())) data.put(p.getKey(), p.getValue());
    if (data.get("lines") instanceof List<?>) data.put("lines", ApiSupport.filterByQuery(ApiSupport.list(data.get("lines")), ApiSupport.queryKeys(query), query));
    return data;
  }

  public Map<String, Object> postRfqIdAogAcknowledgement(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    LOG.info("rfqs aog-acknowledgement: id={}", id == null ? null : id.replace('\n', '_').replace('\r', '_'));
    return ApiSupport.recordAction(rfqsStore, id, body, ApiSupport.map(ApiSupport.data("RfqsService.postRfqIdAogAcknowledgement.action")), ApiSupport.map(ApiSupport.data("RfqsService.postRfqIdAogAcknowledgement.sample")), ApiSupport.list(ApiSupport.data("RfqsService.postRfqIdAogAcknowledgement.lookups")), null, "rfq");
  }

  public Map<String, Object> get(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    List<Map<String, Object>> items;
    try {
      items = rfqsStore.findAll(ApiSupport.withoutParams(query, ApiSupport.strings(ApiSupport.data("RfqsService.get.filterParams"))));
    } catch (RuntimeException e) {
      // a real database's failure is reported, never answered with sample rows
      if (ApiSupport.isProduction() || !rfqsStore.mockWhenEmpty()) throw e;
      items = List.of();
    }
    if (items.isEmpty() && rfqsStore.mockWhenEmpty()) {
      LOG.info("[MockDataFallback] rfqs: no records stored - serving design sample data mock data");
      List<Map<String, Object>> sample = ApiSupport.sorted(ApiSupport.byStoryFilters(ApiSupport.filterByQuery(ApiSupport.list(ApiSupport.data("RfqsService.get.mock")), ApiSupport.strings(ApiSupport.data("RfqsService.get.queryKeys")), query), ApiSupport.data("RfqsService.get.storyFilters"), query), ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query);
      return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("RfqsService.get.mockSiblings")), "items", ApiSupport.page(sample, ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query), true), sample.size(), ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query);
    }
    List<Map<String, Object>> rows = ApiSupport.sorted(ApiSupport.byStoryFilters(ApiSupport.search(items, ApiSupport.strings(ApiSupport.data("RfqsService.get.searchKeys")), query), ApiSupport.data("RfqsService.get.storyFilters"), query), ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query);
    return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("RfqsService.get.siblings")), "items", ApiSupport.page(rows, ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query), false), rows.size(), ApiSupport.map(ApiSupport.data("RfqsService.get.listQuery")), query);
  }

  public Map<String, Object> getRfqIdLines(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String parentId = params == null ? null : params.get("rfqId");
    if (parentId == null || (rfqsStore.findById(parentId) == null && rfqsStore.findByField("rfqId", parentId) == null)) return ApiSupport.fail("rfq not found");
    Map<String, String> scoped = new LinkedHashMap<>(query == null ? Map.of() : query);
    scoped.put("rfqId", parentId);
    List<Map<String, Object>> rows = linesStore.findAll(scoped);
    // while no child is stored at all, the story's example rows, as this parent's
    if (rows.isEmpty() && linesStore.mockWhenEmpty() && linesStore.findAll(Map.of()).isEmpty()) {
      List<Map<String, Object>> sample = new java.util.ArrayList<>();
      for (Map<String, Object> row : ApiSupport.list(ApiSupport.data("RfqsService.getRfqIdLines.sampleRows"))) {
        Map<String, Object> copy = new LinkedHashMap<>(row);
        copy.put("rfqId", parentId);
        sample.add(copy);
      }
      Map<String, Object> result = ApiSupport.ok(sample);
      result.put("mockData", true);
      return result;
    }
    return ApiSupport.ok(rows);
  }

  public Map<String, Object> putRfqIdLinesLineId(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String parentId = params == null ? null : params.get("rfqId");
    if (parentId == null || (rfqsStore.findById(parentId) == null && rfqsStore.findByField("rfqId", parentId) == null)) return ApiSupport.fail("rfq not found");
    // while no child is stored at all, the rows its list shows are stored first, as this parent's
    if (linesStore.mockWhenEmpty() && linesStore.findAll(Map.of()).isEmpty()) {
      for (Map<String, Object> row : ApiSupport.list(ApiSupport.data("RfqsService.putRfqIdLinesLineId.sampleRows"))) {
        Map<String, Object> copy = new LinkedHashMap<>(row);
        copy.put("rfqId", parentId);
        linesStore.seed(copy);
      }
    }
    Map<String, Object> existing = linesStore.findById((params == null ? null : params.get("lineId")));
    if (existing == null && (params == null ? null : params.get("lineId")) != null) existing = linesStore.findByField("lineId", (params == null ? null : params.get("lineId")));
    boolean owned = existing != null && parentId.equals(String.valueOf(existing.get("rfqId")));
    Map<String, Object> payload = ApiSupport.pick(body, ApiSupport.strings(ApiSupport.data("RfqsService.putRfqIdLinesLineId.allowed")));
    payload.put("rfqId", parentId);
    Map<String, Object> updated;
    if (owned) updated = linesStore.update(String.valueOf(existing.get("id")), payload);
    else if (existing == null) updated = linesStore.create(payload);
    else updated = null;
    if (updated == null) return ApiSupport.fail("line not found");
    return ApiSupport.shownReturn(updated, ApiSupport.map(ApiSupport.data("RfqsService.putRfqIdLinesLineId.shown")), false);
  }

  public Map<String, Object> getRfqIdAvailabilityPricing(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    if (id == null || (rfqsStore.findById(id) == null && rfqsStore.findByField("rfqId", id) == null)) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdAvailabilityPricing.answer"));
    if (params != null) for (Map.Entry<String, String> p : params.entrySet()) if (data.containsKey(p.getKey())) data.put(p.getKey(), p.getValue());
    Map<String, Object> owner = rfqsStore.findById(id);
    if (owner == null) owner = rfqsStore.findByField("rfqId", id);
    if (owner != null && owner.get("__rows:availability-pricing:lines") instanceof List<?> kept) data.put("lines", kept);
    if (data.get("lines") instanceof List<?>) data.put("lines", ApiSupport.filterByQuery(ApiSupport.list(data.get("lines")), ApiSupport.queryKeys(query), query));
    return data;
  }

  public Map<String, Object> post(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    return ApiSupport.map(ApiSupport.data("RfqsService.post.payload"));
  }

  public Map<String, Object> postRfqIdRelease(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    LOG.info("rfqs release: id={}", id == null ? null : id.replace('\n', '_').replace('\r', '_'));
    return ApiSupport.recordAction(rfqsStore, id, body, ApiSupport.map(ApiSupport.data("RfqsService.postRfqIdRelease.action")), ApiSupport.map(ApiSupport.data("RfqsService.postRfqIdRelease.sample")), ApiSupport.list(ApiSupport.data("RfqsService.postRfqIdRelease.lookups")), null, "rfq");
  }

  public Map<String, Object> getRfqIdPartResolutionSummary(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    if (id == null || (rfqsStore.findById(id) == null && rfqsStore.findByField("rfqId", id) == null)) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdPartResolutionSummary.example"));
    if (params != null) for (Map.Entry<String, String> p : params.entrySet()) if (data.containsKey(p.getKey())) data.put(p.getKey(), p.getValue());
    Map<String, Object> result = ApiSupport.ok(data);
    result.put("mockData", true);
    return result;
  }

  public Map<String, Object> getRfqIdAogTimer(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    if (id == null || (rfqsStore.findById(id) == null && rfqsStore.findByField("rfqId", id) == null)) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdAogTimer.example"));
    if (params != null) for (Map.Entry<String, String> p : params.entrySet()) if (data.containsKey(p.getKey())) data.put(p.getKey(), p.getValue());
    Map<String, Object> record = rfqsStore.findById(id);
    if (record == null) record = rfqsStore.findByField("rfqId", id);
    if (record != null) for (String f : ApiSupport.strings(ApiSupport.data("RfqsService.getRfqIdAogTimer.fromRecord"))) if (record.get(f) != null) data.put(f, record.get(f));
    ApiSupport.runClock(data, record, rfqsStore, ApiSupport.map(ApiSupport.data("RfqsService.getRfqIdAogTimer.clock")));
    Map<String, Object> result = ApiSupport.ok(data);
    result.put("mockData", true);
    return result;
  }

  public Map<String, Object> getSummary(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    return ApiSupport.map(ApiSupport.data("RfqsService.getSummary.payload"));
  }

  public Map<String, Object> getAogPending(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    List<Map<String, Object>> items;
    try {
      items = rfqsStore.findAll(ApiSupport.withoutParams(query, ApiSupport.strings(ApiSupport.data("RfqsService.getAogPending.filterParams"))));
    } catch (RuntimeException e) {
      // a real database's failure is reported, never answered with sample rows
      if (ApiSupport.isProduction() || !rfqsStore.mockWhenEmpty()) throw e;
      items = List.of();
    }
    if (items.isEmpty() && rfqsStore.mockWhenEmpty()) {
      LOG.info("[MockDataFallback] rfqs: no records stored - serving design sample data mock data");
      List<Map<String, Object>> sample = ApiSupport.sorted(ApiSupport.byStoryFilters(ApiSupport.filterByQuery(ApiSupport.list(ApiSupport.data("RfqsService.getAogPending.mock")), ApiSupport.strings(ApiSupport.data("RfqsService.getAogPending.queryKeys")), query), ApiSupport.data("RfqsService.getAogPending.storyFilters"), query), ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query);
      return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.mockSiblings")), "items", ApiSupport.page(sample, ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query), true), sample.size(), ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query);
    }
    List<Map<String, Object>> rows = ApiSupport.sorted(ApiSupport.byStoryFilters(items, ApiSupport.data("RfqsService.getAogPending.storyFilters"), query), ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query);
    return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.siblings")), "items", ApiSupport.page(rows, ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query), false), rows.size(), ApiSupport.map(ApiSupport.data("RfqsService.getAogPending.listQuery")), query);
  }

  public Map<String, Object> getRfqId(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("rfqId"));
    Map<String, Object> record = rfqsStore.findById(id);
    if (record == null && id != null) record = rfqsStore.findByField("rfqId", id);
    if (record != null) return ApiSupport.ok(record);
    // sample data only while the table has no records at all, or for an id the design's rows show: another unknown id among stored records is not found
    if (!rfqsStore.mockWhenEmpty() || (record == null && !rfqsStore.findAll(Map.of()).isEmpty() && ApiSupport.lookup(ApiSupport.list(ApiSupport.data("RfqsService.getRfqId.lookups")), id).isEmpty())) return ApiSupport.fail("rfq not found");
    Map<String, Object> data = ApiSupport.map(ApiSupport.data("RfqsService.getRfqId.example"));
    data.putAll(ApiSupport.lookup(ApiSupport.list(ApiSupport.data("RfqsService.getRfqId.lookups")), id));
    if (id != null) data.put("rfqId", id);
    Map<String, Object> result = ApiSupport.ok(data);
    result.put("mockData", true);
    return result;
  }
}
