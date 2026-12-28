package com.insurance.master.service;


import com.insurance.master.dto.BulkCompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingResponse;

import java.util.List;
import java.util.UUID;

public interface CompulsoryPricingService {

    CompulsoryPricingResponse createPricing(
            CompulsoryPricingRequest request
    );

    CompulsoryPricingResponse getPricingById(UUID id);

    List<CompulsoryPricingResponse> getPricingByPolicyYear(
            UUID policyYearId
    );

    CompulsoryPricingResponse getApplicablePricing(
            UUID policyYearId,
            Integer lawyerCount
    );

    CompulsoryPricingResponse updatePricing(
            UUID id,
            CompulsoryPricingRequest request
    );
    List<CompulsoryPricingResponse> createBulkPricing(
            BulkCompulsoryPricingRequest request
    );
    void deletePricing(UUID id);
}
