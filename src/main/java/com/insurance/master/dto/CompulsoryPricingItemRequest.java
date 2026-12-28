package com.insurance.master.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CompulsoryPricingItemRequest(

        @NotNull
        @Min(1)
        @Max(20)
        Integer lawyerCount,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal limitAmount,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal excessAmount,

        @NotNull
        @DecimalMin("0.01")
        BigDecimal premiumAmount,

        boolean active

) {}
