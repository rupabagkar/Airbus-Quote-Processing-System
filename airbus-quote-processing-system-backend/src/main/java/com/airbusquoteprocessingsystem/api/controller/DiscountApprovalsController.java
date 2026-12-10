package com.airbusquoteprocessingsystem.api.controller;

import com.airbusquoteprocessingsystem.api.dto.DiscountApprovalsPostApprovalIdDecisionRequest;
import com.airbusquoteprocessingsystem.api.service.DiscountApprovalsService;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;

/** HTTP routes for /api/discount-approvals - generated from the API contracts. */
@RestController
public class DiscountApprovalsController {
  private final DiscountApprovalsService discountApprovalsService;

  public DiscountApprovalsController(DiscountApprovalsService discountApprovalsService) {
    this.discountApprovalsService = discountApprovalsService;
  }

  @GetMapping("/api/v1/discount-approvals")
  public ResponseEntity<Object> get(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(discountApprovalsService.get(Map.of(), params, query), false);
  }

  @PostMapping("/api/v1/discount-approvals/{approvalId}/decision")
  public ResponseEntity<Object> postApprovalIdDecision(@Valid @RequestBody(required = false) DiscountApprovalsPostApprovalIdDecisionRequest request, @PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    Map<String, Object> body = RequestValidation.present(request, DiscountApprovalsPostApprovalIdDecisionRequest::empty).toMap();
    return ApiSupport.respond(discountApprovalsService.postApprovalIdDecision(body, params, query), false);
  }

  @GetMapping("/api/v1/discount-approvals/summary")
  public ResponseEntity<Object> getSummary(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(discountApprovalsService.getSummary(Map.of(), params, query), false);
  }
}
