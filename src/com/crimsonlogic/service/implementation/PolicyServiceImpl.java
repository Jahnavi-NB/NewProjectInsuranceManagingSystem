package com.crimsonlogic.service.implementation;

import com.crimsonlogic.entity.abstracts.Policy;
import com.crimsonlogic.repository.PolicyRepository;
import com.crimsonlogic.service.functionalservices.PolicyService;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PolicyServiceImpl implements PolicyService {
    private final PolicyRepository repository;

    public PolicyServiceImpl(PolicyRepository policyRepository){
        this.repository = policyRepository;
    }

    // Create Policy
    @Override
    public boolean addPolicy(Policy policy){
        return repository.addPolicy(policy);
    }

    // Search Policy
    @Override
    public Optional<Policy> getPolicy(String policyNo){
        return repository.getPolicy(policyNo);
    }

    // Update Policy
    @Override
    public boolean updatePolicy(Policy policy){
        return repository.updatePolicy(policy);
    }

    // Delete Policy
    @Override
    public boolean deletePolicy(String policyNo){
        return repository.deletePolicy(policyNo);
    }

    // Display All Policies
    @Override
    public List<Policy> getAllPolicies(){
        return repository
                .getAllPolicies()
                .stream()
                .collect(Collectors.toList());
    }

    // Stream API - Active Policies
    @Override
    public List<Policy> getActivePolicies(){
        return repository
                .getAllPolicies()
                .stream()
                .filter(p ->
                        "ACTIVE".equalsIgnoreCase(
                                p.getStatus()))
                .collect(Collectors.toList());
    }

    // Comparator Sorting By Premium
    @Override
    public List<Policy> sortByPremium(){
        return repository
                .getAllPolicies()
                .stream()
                .sorted(
                        Comparator.comparingDouble(
                                Policy::getPremiumAmount))
                .collect(Collectors.toList());
    }

    // Highest Premium Policy
    @Override
    public Optional<Policy> highestPremiumPolicy(){
        return repository
                .getAllPolicies()
                .stream()
                .max(Comparator.comparingDouble(
                        Policy::getPremiumAmount));
    }

}