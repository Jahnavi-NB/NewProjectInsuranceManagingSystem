package com.crimsonlogic.repository;

import com.crimsonlogic.entity.abstracts.Policy;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class PolicyRepository {

    private final Map<String, Policy> policyMap = new HashMap<>();

    public boolean addPolicy(Policy policy) {

        if (policyMap.containsKey(policy.getPolicyNumber())) {
            return false;
        }

        policyMap.put(policy.getPolicyNumber(), policy);
        return true;
    }

    public Optional<Policy> getPolicy(String policyNumber) {
        return Optional.ofNullable(policyMap.get(policyNumber));
    }

    public boolean updatePolicy(Policy policy) {

        if (!policyMap.containsKey(policy.getPolicyNumber())) {
            return false;
        }

        policyMap.put(policy.getPolicyNumber(), policy);
        return true;
    }

    public boolean deletePolicy(String policyNumber) {
        return policyMap.remove(policyNumber) != null;
    }

    public Collection<Policy> getAllPolicies() {
        return policyMap.values();
    }

    // Checks whether a policy exists
    public boolean exists(String policyNumber) {
        return policyMap.containsKey(policyNumber);
    }

    public int count() {
        return policyMap.size();
    }
}