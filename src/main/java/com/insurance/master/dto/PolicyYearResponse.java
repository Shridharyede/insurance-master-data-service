package com.insurance.master.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record PolicyYearResponse(
        UUID id,
        Integer policyYear,
        LocalDate startDate,
        LocalDate endDate,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {}
