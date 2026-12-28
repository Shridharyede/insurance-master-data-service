package com.insurance.master.repository;

import com.insurance.master.entity.PolicyYear;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PolicyYearRepository
        extends JpaRepository<PolicyYear, UUID> {

    boolean existsByPolicyYear(Integer policyYear);

    boolean existsByPolicyYearAndIdNot(
            Integer policyYear,
            UUID id
    );

    Optional<PolicyYear> findByPolicyYear(Integer policyYear);

    Optional<PolicyYear> findByActiveTrue();

    List<PolicyYear> findAllByOrderByPolicyYearDesc();
}