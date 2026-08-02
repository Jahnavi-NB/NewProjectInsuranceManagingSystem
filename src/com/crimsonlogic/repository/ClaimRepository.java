package com.crimsonlogic.repository;

import com.crimsonlogic.entity.Claim;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;

public class ClaimRepository {

    private final Map<String, Claim> claimMap = new HashMap<>();

    // For High Priority Claims
    private final PriorityQueue<Claim> priorityClaims =
            new PriorityQueue<>();

    public boolean addClaim(Claim claim) {

        if (claimMap.containsKey(claim.getClaimId())) {
            return false;
        }

        claimMap.put(claim.getClaimId(), claim);
        priorityClaims.offer(claim);
        return true;
    }

    public Optional<Claim> getClaim(String claimId) {
        return Optional.ofNullable(claimMap.get(claimId));
    }

    public boolean updateClaim(Claim claim) {

        if (!claimMap.containsKey(claim.getClaimId())) {
            return false;
        }

        priorityClaims.remove(claimMap.get(claim.getClaimId()));
        claimMap.put(claim.getClaimId(), claim);
        priorityClaims.offer(claim);
        return true;
    }

    public boolean deleteClaim(String claimId) {

        Claim claim = claimMap.remove(claimId);

        if (claim != null) {
            priorityClaims.remove(claim);
            return true;
        }
        return false;
    }

    public Collection<Claim> getAllClaims() {
        return claimMap.values();
    }

}