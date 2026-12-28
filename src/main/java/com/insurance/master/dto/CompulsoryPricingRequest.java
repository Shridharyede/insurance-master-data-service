package com.insurance.master.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.UUID;

public record CompulsoryPricingRequest(

        @NotNull(message = "Policy year ID is required")
        UUID policyYearId,

        @NotNull(message = "Lawyer count is required")
        @Min(value = 1, message = "Minimum lawyer count is 1")
        @Max(value = 20, message = "Maximum lawyer count is 20")
        Integer lawyerCount,

        @NotNull
        @DecimalMin(value = "0.01", message = "Limit must be greater than zero")
        BigDecimal limitAmount,

        @NotNull
        @DecimalMin(value = "0.00", message = "Excess cannot be negative")
        BigDecimal excessAmount,

        @NotNull
        @DecimalMin(value = "0.01", message = "Premium must be greater than zero")
        BigDecimal premiumAmount,

        boolean active

) {}
