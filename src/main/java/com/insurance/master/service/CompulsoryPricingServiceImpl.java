package com.insurance.master.service;

import com.insurance.master.dto.BulkCompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingRequest;
import com.insurance.master.dto.CompulsoryPricingResponse;
import com.insurance.master.entity.CompulsoryPricing;
import com.insurance.master.entity.PolicyYear;
import com.insurance.master.repository.CompulsoryPricingRepository;
import com.insurance.master.repository.PolicyYearRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CompulsoryPricingServiceImpl
        implements CompulsoryPricingService {

    private final CompulsoryPricingRepository pricingRepository;
    private final PolicyYearRepository policyYearRepository;

    @Override
    public CompulsoryPricingResponse createPricing(
            CompulsoryPricingRequest request
    ) {

        PolicyYear policyYear = getPolicyYear(request.policyYearId());

        if (pricingRepository.existsByPolicyYear_IdAndLawyerCount(
                request.policyYearId(), request.lawyerCount())) {

            throw new IllegalArgumentException(
                    "Pricing already exists for this policy year and lawyer count"
            );
        }

        CompulsoryPricing pricing = new CompulsoryPricing();

        pricing.setPolicyYear(policyYear);
        pricing.setLawyerCount(request.lawyerCount());
        pricing.setLimitAmount(request.limitAmount());
        pricing.setExcessAmount(request.excessAmount());
        pricing.setPremiumAmount(request.premiumAmount());
        pricing.setActive(request.active());

        return toResponse(pricingRepository.save(pricing));
    }

    @Override
    @Transactional(readOnly = true)
    public CompulsoryPricingResponse getPricingById(UUID id) {

        CompulsoryPricing pricing = pricingRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Compulsory pricing not found"
                        )
                );

        return toResponse(pricing);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompulsoryPricingResponse> getPricingByPolicyYear(
            UUID policyYearId
    ) {

        getPolicyYear(policyYearId);

        return pricingRepository
                .findByPolicyYear_IdOrderByLawyerCountAsc(policyYearId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompulsoryPricingResponse getApplicablePricing(
            UUID policyYearId,
            Integer lawyerCount
    ) {

        if (lawyerCount == null || lawyerCount < 1 || lawyerCount > 20) {
            throw new IllegalArgumentException(
                    "Lawyer count must be between 1 and 20"
            );
        }

        getPolicyYear(policyYearId);

        CompulsoryPricing pricing = pricingRepository
                .findByPolicyYear_IdAndLawyerCountAndActiveTrue(
                        policyYearId, lawyerCount
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Applicable compulsory pricing not found"
                        )
                );

        return toResponse(pricing);
    }

    @Override
    public CompulsoryPricingResponse updatePricing(
            UUID id,
            CompulsoryPricingRequest request
    ) {

        CompulsoryPricing pricing = pricingRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Compulsory pricing not found"
                        )
                );

        PolicyYear policyYear = getPolicyYear(request.policyYearId());

        if (pricingRepository.existsByPolicyYear_IdAndLawyerCountAndIdNot(
                request.policyYearId(),
                request.lawyerCount(),
                id
        )) {
            throw new IllegalArgumentException(
                    "Pricing already exists for this policy year and lawyer count"
            );
        }

        pricing.setPolicyYear(policyYear);
        pricing.setLawyerCount(request.lawyerCount());
        pricing.setLimitAmount(request.limitAmount());
        pricing.setExcessAmount(request.excessAmount());
        pricing.setPremiumAmount(request.premiumAmount());
        pricing.setActive(request.active());

        return toResponse(pricingRepository.save(pricing));
    }

    @Override
    public void deletePricing(UUID id) {

        CompulsoryPricing pricing = pricingRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Compulsory pricing not found"
                        )
                );

        pricingRepository.delete(pricing);
    }
    @Override
    @Transactional
    public List<CompulsoryPricingResponse> createBulkPricing(
            BulkCompulsoryPricingRequest request) {

        // 1. Find policy year
        PolicyYear policyYear = policyYearRepository
                .findById(request.policyYearId())
                .orElseThrow(() ->
                        new RuntimeException("Policy year not found"));

        // 2. Check whether pricing already exists
        List<CompulsoryPricing> existingPricing =
                pricingRepository.findByPolicyYear_IdOrderByLawyerCountAsc(
                        request.policyYearId()
                );

        if (!existingPricing.isEmpty()) {
            throw new IllegalStateException(
                    "Pricing already exists for this policy year"
            );
        }

        // 3. Convert request entries into entities
        List<CompulsoryPricing> pricingEntities =
                request.pricings().stream()
                        .map(item -> {
                            CompulsoryPricing pricing =
                                    new CompulsoryPricing();

                            pricing.setPolicyYear(policyYear);
                            pricing.setLawyerCount(item.lawyerCount());
                            pricing.setLimitAmount(item.limitAmount());
                            pricing.setExcessAmount(item.excessAmount());
                            pricing.setPremiumAmount(item.premiumAmount());
                            pricing.setActive(item.active());

                            return pricing;
                        })
                        .toList();

        // 4. Save all 20 entries in one transaction
        List<CompulsoryPricing> savedPricing =
                pricingRepository.saveAllAndFlush(pricingEntities);

        // 5. Convert entities into responses
        return savedPricing.stream()
                .map(this::toResponse)
                .toList();
    }
    private PolicyYear getPolicyYear(UUID policyYearId) {

        return policyYearRepository.findById(policyYearId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Policy year not found"
                        )
                );
    }

    private CompulsoryPricingResponse toResponse(
            CompulsoryPricing pricing
    ) {

        return new CompulsoryPricingResponse(
                pricing.getId(),
                pricing.getPolicyYear().getId(),
                pricing.getPolicyYear().getPolicyYear(),
                pricing.getLawyerCount(),
                pricing.getLimitAmount(),
                pricing.getExcessAmount(),
                pricing.getPremiumAmount(),
                pricing.isActive(),
                pricing.getCreatedAt(),
                pricing.getUpdatedAt()
        );
    }
}
