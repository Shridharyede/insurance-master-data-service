package com.insurance.master.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record CompulsoryPricingResponse(
        UUID id,
        UUID policyYearId,
        Integer policyYear,
        Integer lawyerCount,
        BigDecimal limitAmount,
        BigDecimal excessAmount,
        BigDecimal premiumAmount,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {}