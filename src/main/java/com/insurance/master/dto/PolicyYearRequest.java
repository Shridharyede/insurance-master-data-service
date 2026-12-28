package com.insurance.master.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.AssertTrue;

import java.time.LocalDate;

public record PolicyYearRequest(

        @NotNull
        @Min(2020)
        Integer policyYear,

        @NotNull
        LocalDate startDate,

        @NotNull
        LocalDate endDate,

        boolean active

) {

    @AssertTrue(message = "End date must be after start date")
    public boolean isValidDateRange() {
        return startDate != null
                && endDate != null
                && endDate.isAfter(startDate);
    }
}
