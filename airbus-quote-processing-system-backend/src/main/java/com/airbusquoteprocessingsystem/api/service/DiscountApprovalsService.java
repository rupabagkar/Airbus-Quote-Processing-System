package com.airbusquoteprocessingsystem.api.service;

import com.airbusquoteprocessingsystem.api.persistence.DiscountApprovalsStore;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** Business logic for /api/discount-approvals - generated from the API contracts. */
@Service
public class DiscountApprovalsService {
  private static final Logger LOG = LoggerFactory.getLogger(DiscountApprovalsService.class);
  private final DiscountApprovalsStore discountApprovalsStore;

  public DiscountApprovalsService(DiscountApprovalsStore discountApprovalsStore) {
    this.discountApprovalsStore = discountApprovalsStore;
  }

  public Map<String, Object> get(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    List<Map<String, Object>> items;
    try {
      items = discountApprovalsStore.findAll(ApiSupport.withoutParams(query, ApiSupport.strings(ApiSupport.data("DiscountApprovalsService.get.filterParams"))));
    } catch (RuntimeException e) {
      // a real database's failure is reported, never answered with sample rows
      if (ApiSupport.isProduction() || !discountApprovalsStore.mockWhenEmpty()) throw e;
      items = List.of();
    }
    if (items.isEmpty() && discountApprovalsStore.mockWhenEmpty()) {
      LOG.info("[MockDataFallback] discount-approvals: no records stored - serving design sample data mock data");
      List<Map<String, Object>> sample = ApiSupport.sorted(ApiSupport.byStoryFilters(ApiSupport.filterByQuery(ApiSupport.list(ApiSupport.data("DiscountApprovalsService.get.mock")), ApiSupport.strings(ApiSupport.data("DiscountApprovalsService.get.queryKeys")), query), ApiSupport.data("DiscountApprovalsService.get.storyFilters"), query), ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query);
      return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.mockSiblings")), "items", ApiSupport.page(sample, ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query), true), sample.size(), ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query);
    }
    List<Map<String, Object>> rows = ApiSupport.sorted(ApiSupport.byStoryFilters(items, ApiSupport.data("DiscountApprovalsService.get.storyFilters"), query), ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query);
    return ApiSupport.paging(ApiSupport.envelope(ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.siblings")), "items", ApiSupport.page(rows, ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query), false), rows.size(), ApiSupport.map(ApiSupport.data("DiscountApprovalsService.get.listQuery")), query);
  }

  public Map<String, Object> postApprovalIdDecision(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    String id = (params == null ? null : params.get("approvalId"));
    LOG.info("discount-approvals decision: id={}", id == null ? null : id.replace('\n', '_').replace('\r', '_'));
    return ApiSupport.recordAction(discountApprovalsStore, id, body, ApiSupport.map(ApiSupport.data("DiscountApprovalsService.postApprovalIdDecision.action")), ApiSupport.map(ApiSupport.data("DiscountApprovalsService.postApprovalIdDecision.sample")), ApiSupport.list(ApiSupport.data("DiscountApprovalsService.postApprovalIdDecision.lookups")), null, "discount-approval");
  }

  public Map<String, Object> getSummary(Map<String, Object> body, Map<String, String> params, Map<String, String> query) {
    return ApiSupport.map(ApiSupport.data("DiscountApprovalsService.getSummary.payload"));
  }
}
