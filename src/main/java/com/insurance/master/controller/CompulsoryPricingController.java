package com.insurance.master.controller;

import com.insurance.master.dto.BulkCompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingResponse;
import com.insurance.master.service.CompulsoryPricingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/masters/compulsory-pricing")
@RequiredArgsConstructor
public class CompulsoryPricingController {

    private final CompulsoryPricingService pricingService;

    @PostMapping
    public ResponseEntity<CompulsoryPricingResponse> createPricing(
            @Valid @RequestBody CompulsoryPricingRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pricingService.createPricing(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompulsoryPricingResponse> getPricingById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
                pricingService.getPricingById(id)
        );
    }

    @GetMapping("/policy-year/{policyYearId}")
    public ResponseEntity<List<CompulsoryPricingResponse>> getPricingByPolicyYear(
            @PathVariable UUID policyYearId
    ) {
        return ResponseEntity.ok(
                pricingService.getPricingByPolicyYear(policyYearId)
        );
    }

    @GetMapping("/policy-year/{policyYearId}/lawyers/{lawyerCount}")
    public ResponseEntity<CompulsoryPricingResponse> getApplicablePricing(
            @PathVariable UUID policyYearId,
            @PathVariable Integer lawyerCount
    ) {
        return ResponseEntity.ok(
                pricingService.getApplicablePricing(
                        policyYearId,
                        lawyerCount
                )
        );
    }
    @PostMapping("/bulk")
    public ResponseEntity<List<CompulsoryPricingResponse>> createBulkPricing(
            @Valid @RequestBody BulkCompulsoryPricingRequest request) {

        List<CompulsoryPricingResponse> response =
                pricingService.createBulkPricing(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CompulsoryPricingResponse> updatePricing(
            @PathVariable UUID id,
            @Valid @RequestBody CompulsoryPricingRequest request
    ) {
        return ResponseEntity.ok(
                pricingService.updatePricing(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePricing(
            @PathVariable UUID id
    ) {
        pricingService.deletePricing(id);

        return ResponseEntity.noContent().build();
    }
}