package com.crimsonlogic.service.functionalservices;

import com.crimsonlogic.entity.Claim;

import java.util.List;
import java.util.Optional;

public interface ClaimService {

    // Add Claim
    boolean addClaim(Claim claim);

    // Get Claim
    Optional<Claim> getClaim(String id);

    // Update Claim
    boolean updateClaim(Claim claim);

    // Delete Claim
    boolean deleteClaim(String id);

    // Get All Claims
    List<Claim> getAllClaims();

    // Pending Claims
    List<Claim> getPendingClaims();

    // Top 5 Highest Claims
    List<Claim> topFiveClaims();

    // Total Claim Amount
    double totalClaimAmount();

    // Search By Status
    List<Claim> searchByStatus(String status);

}