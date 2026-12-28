package com.insurance.master.repository;

import com.insurance.master.entity.CompulsoryPricing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CompulsoryPricingRepository
        extends JpaRepository<CompulsoryPricing, UUID> {

    boolean existsByPolicyYear_IdAndLawyerCount(
            UUID policyYearId,
            Integer lawyerCount
    );

    boolean existsByPolicyYear_IdAndLawyerCountAndIdNot(
            UUID policyYearId,
            Integer lawyerCount,
            UUID id
    );

    List<CompulsoryPricing> findByPolicyYear_IdOrderByLawyerCountAsc(
            UUID policyYearId
    );

    Optional<CompulsoryPricing>
    findByPolicyYear_IdAndLawyerCountAndActiveTrue(
            UUID policyYearId,
            Integer lawyerCount
    );
}
