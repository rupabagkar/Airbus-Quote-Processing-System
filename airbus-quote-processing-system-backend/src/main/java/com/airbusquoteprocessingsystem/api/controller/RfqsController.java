package com.airbusquoteprocessingsystem.api.controller;

import com.airbusquoteprocessingsystem.api.dto.RfqsPostRequest;
import com.airbusquoteprocessingsystem.api.dto.RfqsPostRfqIdAogAcknowledgementRequest;
import com.airbusquoteprocessingsystem.api.dto.RfqsPostRfqIdReleaseRequest;
import com.airbusquoteprocessingsystem.api.dto.RfqsPutRfqIdLinesLineIdRequest;
import com.airbusquoteprocessingsystem.api.service.RfqsService;
import com.airbusquoteprocessingsystem.api.support.ApiSupport;
import com.airbusquoteprocessingsystem.api.support.RequestValidation;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartHttpServletRequest;

/** HTTP routes for /api/rfqs - generated from the API contracts. */
@RestController
public class RfqsController {
  private final RfqsService rfqsService;

  public RfqsController(RfqsService rfqsService) {
    this.rfqsService = rfqsService;
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/lines/{lineId}/alternates")
  public ResponseEntity<Object> getRfqIdLinesLineIdAlternates(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdLinesLineIdAlternates(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/part-resolution")
  public ResponseEntity<Object> getRfqIdPartResolution(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdPartResolution(Map.of(), params, query), false);
  }

  @PostMapping("/api/v1/rfqs/{rfqId}/aog-acknowledgement")
  public ResponseEntity<Object> postRfqIdAogAcknowledgement(@Valid @RequestBody(required = false) RfqsPostRfqIdAogAcknowledgementRequest request, @PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    Map<String, Object> body = RequestValidation.present(request, RfqsPostRfqIdAogAcknowledgementRequest::empty).toMap();
    return ApiSupport.respond(rfqsService.postRfqIdAogAcknowledgement(body, params, query), false);
  }

  @GetMapping("/api/v1/rfqs")
  public ResponseEntity<Object> get(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.get(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/lines")
  public ResponseEntity<Object> getRfqIdLines(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdLines(Map.of(), params, query), false);
  }

  @PutMapping("/api/v1/rfqs/{rfqId}/lines/{lineId}")
  public ResponseEntity<Object> putRfqIdLinesLineId(@Valid @RequestBody(required = false) RfqsPutRfqIdLinesLineIdRequest request, @PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    Map<String, Object> body = RequestValidation.present(request, RfqsPutRfqIdLinesLineIdRequest::empty).toMap();
    return ApiSupport.respond(rfqsService.putRfqIdLinesLineId(body, params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/availability-pricing")
  public ResponseEntity<Object> getRfqIdAvailabilityPricing(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdAvailabilityPricing(Map.of(), params, query), false);
  }

  @PostMapping("/api/v1/rfqs")
  public ResponseEntity<Object> post(@Valid @RequestBody(required = false) RfqsPostRequest request, @PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    Map<String, Object> body = RequestValidation.present(request, RfqsPostRequest::empty).toMap();
    return ApiSupport.respond(rfqsService.post(body, params, query), true);
  }

  @PostMapping("/api/v1/rfqs/{rfqId}/release")
  public ResponseEntity<Object> postRfqIdRelease(@Valid @RequestBody(required = false) RfqsPostRfqIdReleaseRequest request, @PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    Map<String, Object> body = RequestValidation.present(request, RfqsPostRfqIdReleaseRequest::empty).toMap();
    return ApiSupport.respond(rfqsService.postRfqIdRelease(body, params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/part-resolution/summary")
  public ResponseEntity<Object> getRfqIdPartResolutionSummary(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdPartResolutionSummary(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}/aog-timer")
  public ResponseEntity<Object> getRfqIdAogTimer(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqIdAogTimer(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/summary")
  public ResponseEntity<Object> getSummary(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getSummary(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/aog-pending")
  public ResponseEntity<Object> getAogPending(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getAogPending(Map.of(), params, query), false);
  }

  @GetMapping("/api/v1/rfqs/{rfqId}")
  public ResponseEntity<Object> getRfqId(@PathVariable Map<String, String> params, @RequestParam Map<String, String> query) {
    return ApiSupport.respond(rfqsService.getRfqId(Map.of(), params, query), false);
  }
}
