package com.insurance.master.service;
;

import com.insurance.master.dto.PolicyYearRequest;
import com.insurance.master.dto.PolicyYearResponse;
import com.insurance.master.entity.PolicyYear;
import com.insurance.master.repository.PolicyYearRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PolicyYearServiceImpl implements PolicyYearService {

    private final PolicyYearRepository policyYearRepository;

    @Override
    public PolicyYearResponse createPolicyYear(PolicyYearRequest request) {

        if (policyYearRepository.existsByPolicyYear(request.policyYear())) {
            throw new IllegalArgumentException(
                    "Policy year already exists"
            );
        }

        PolicyYear policyYear = new PolicyYear();

        policyYear.setPolicyYear(request.policyYear());
        policyYear.setStartDate(request.startDate());
        policyYear.setEndDate(request.endDate());

        // Keep inactive initially.
        policyYear.setActive(false);

        PolicyYear saved = policyYearRepository.save(policyYear);

        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PolicyYearResponse getPolicyYear(UUID id) {

        PolicyYear policyYear = policyYearRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Policy year not found")
                );

        return toResponse(policyYear);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PolicyYearResponse> getAllPolicyYears() {

        return policyYearRepository
                .findAllByOrderByPolicyYearDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public PolicyYearResponse updatePolicyYear(
            UUID id,
            PolicyYearRequest request
    ) {

        PolicyYear policyYear = policyYearRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Policy year not found")
                );

        if (policyYearRepository.existsByPolicyYearAndIdNot(
                request.policyYear(), id)) {

            throw new IllegalArgumentException(
                    "Policy year already exists"
            );
        }

        policyYear.setPolicyYear(request.policyYear());
        policyYear.setStartDate(request.startDate());
        policyYear.setEndDate(request.endDate());
        policyYear.setActive(request.active());

        PolicyYear updated = policyYearRepository.save(policyYear);

        return toResponse(updated);
    }

    @Override
    public void deletePolicyYear(UUID id) {

        PolicyYear policyYear = policyYearRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Policy year not found")
                );

        policyYearRepository.delete(policyYear);
    }
    @Override
    @Transactional(readOnly = true)
    public PolicyYearResponse getActivePolicyYear() {

        PolicyYear policyYear = policyYearRepository.findByActiveTrue()
                .orElseThrow(() ->
                        new IllegalStateException(
                                "No active policy year found"
                        )
                );

        return toResponse(policyYear);
    }
    private PolicyYearResponse toResponse(PolicyYear policyYear) {

        return new PolicyYearResponse(
                policyYear.getId(),
                policyYear.getPolicyYear(),
                policyYear.getStartDate(),
                policyYear.getEndDate(),
                policyYear.isActive(),
                policyYear.getCreatedAt(),
                policyYear.getUpdatedAt()
        );
    }
}