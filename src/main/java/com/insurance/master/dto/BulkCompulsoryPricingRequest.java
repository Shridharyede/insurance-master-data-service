package com.insurance.master.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record BulkCompulsoryPricingRequest(

        @NotNull(message = "Policy year ID is required")
        UUID policyYearId,

        @NotNull(message = "Pricing list is required")
        @Size(min = 20, max = 20,
                message = "Exactly 20 pricing entries are required")
        List<@NotNull @Valid CompulsoryPricingItemRequest> pricings

) {

    @AssertTrue(message = "Lawyer counts must contain every value from 1 to 20 exactly once")
    public boolean isValidLawyerCounts() {

        if (pricings == null || pricings.size() != 20) {
            return false;
        }

        return pricings.stream()
                .map(CompulsoryPricingItemRequest::lawyerCount)
                .allMatch(count -> count != null && count >= 1 && count <= 20)
                && pricings.stream()
                .map(CompulsoryPricingItemRequest::lawyerCount)
                .distinct()
                .count() == 20;
    }
}
