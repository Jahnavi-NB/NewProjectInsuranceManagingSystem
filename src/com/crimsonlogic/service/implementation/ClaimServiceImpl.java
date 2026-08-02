package com.crimsonlogic.service.implementation;

import com.crimsonlogic.entity.Claim;
import com.crimsonlogic.exception.InvalidClaimAmountException;
import com.crimsonlogic.exception.InvalidClaimStatusException;
import com.crimsonlogic.repository.ClaimRepository;
import com.crimsonlogic.service.functionalservices.ClaimService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository repository;

    public ClaimServiceImpl(ClaimRepository repository){
        this.repository = repository;
    }

    // Add Claim
    @Override
    public boolean addClaim(Claim claim) {

        try {
            claim.validateClaimAmount();
        } catch (InvalidClaimAmountException e) {
            throw new RuntimeException(e);
        }

        try {
            claim.validateClaimStatus();
        } catch (InvalidClaimStatusException e) {
            throw new RuntimeException(e);
        }

        return repository.addClaim(claim);
    }

    // Get Claim
    @Override
    public Optional<Claim> getClaim(String id){
        return repository.getClaim(id);
    }

    // Update Claim
    @Override
    public boolean updateClaim(Claim claim){
        return repository.updateClaim(claim);
    }

    // Delete Claim
    @Override
    public boolean deleteClaim(String id){
        return repository.deleteClaim(id);
    }

    // Get All Claims
    @Override
    public List<Claim> getAllClaims(){

        return repository
                .getAllClaims()
                .stream()
                .collect(Collectors.toList());
    }

    // Pending Claims
    @Override
    public List<Claim> getPendingClaims(){
        return repository
                .getAllClaims()
                .stream()
                .filter(c ->
                        c.getClaimStatus()
                                .equalsIgnoreCase("PENDING"))
                .collect(Collectors.toList());

    }

    // Top 5 Highest Claims
    @Override
    public List<Claim> topFiveClaims(){
        return repository
                .getAllClaims()
                .stream()
                .sorted()
                .limit(5)
                .collect(Collectors.toList());

    }

    // Total Claim Amount
    @Override
    public double totalClaimAmount(){
        return repository
                .getAllClaims()
                .stream()
                .mapToDouble(
                        Claim::getClaimAmount)
                .sum();

    }

    // Claims By Status
    @Override
    public List<Claim> searchByStatus(String status){
        return repository
                .getAllClaims()
                .stream()
                .filter(c ->
                        c.getClaimStatus()
                                .equalsIgnoreCase(status))
                .collect(Collectors.toList());

    }

}
