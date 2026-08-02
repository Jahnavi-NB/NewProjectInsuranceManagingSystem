package com.crimsonlogic.service.functionalservices;

import com.crimsonlogic.entity.abstracts.Policy;

import java.util.List;
import java.util.Optional;

public interface PolicyService {

    // Create Policy
    boolean addPolicy(Policy policy);

    // Search Policy
    Optional<Policy> getPolicy(String policyNo);

    // Update Policy
    boolean updatePolicy(Policy policy);

    // Delete Policy
    boolean deletePolicy(String policyNo);

    // Display All Policies
    List<Policy> getAllPolicies();

    // Active Policies
    List<Policy> getActivePolicies();

    // Sort Policies By Premium
    List<Policy> sortByPremium();

    // Highest Premium Policy
    Optional<Policy> highestPremiumPolicy();

}