package com.insurance.master.controller;

import com.insurance.master.dto.PolicyYearRequest;
import com.insurance.master.dto.PolicyYearResponse;
import com.insurance.master.service.PolicyYearService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/masters/policy-years")
@RequiredArgsConstructor
public class PolicyYearController {

    private final PolicyYearService policyYearService;

    @PostMapping
    public ResponseEntity<PolicyYearResponse> createPolicyYear(
            @Valid @RequestBody PolicyYearRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(policyYearService.createPolicyYear(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolicyYearResponse> getPolicyYear(
            @PathVariable UUID id
    ) {

        return ResponseEntity.ok(
                policyYearService.getPolicyYear(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<PolicyYearResponse>> getAllPolicyYears() {

        return ResponseEntity.ok(
                policyYearService.getAllPolicyYears()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolicyYearResponse> updatePolicyYear(
            @PathVariable UUID id,
            @Valid @RequestBody PolicyYearRequest request
    ) {

        return ResponseEntity.ok(
                policyYearService.updatePolicyYear(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePolicyYear(
            @PathVariable UUID id
    ) {

        policyYearService.deletePolicyYear(id);

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/active")
    public ResponseEntity<PolicyYearResponse> getActivePolicyYear() {

        return ResponseEntity.ok(
                policyYearService.getActivePolicyYear()
        );
    }
}
