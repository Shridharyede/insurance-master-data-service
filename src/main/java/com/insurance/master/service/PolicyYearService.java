package com.insurance.master.service;

import com.insurance.master.dto.PolicyYearRequest;
import com.insurance.master.dto.PolicyYearResponse;

import java.util.List;
import java.util.UUID;

public interface PolicyYearService {

    PolicyYearResponse createPolicyYear(PolicyYearRequest request);

    PolicyYearResponse getPolicyYear(UUID id);

    List<PolicyYearResponse> getAllPolicyYears();

    PolicyYearResponse updatePolicyYear(
            UUID id,
            PolicyYearRequest request
    );
    PolicyYearResponse getActivePolicyYear();

    void deletePolicyYear(UUID id);
}