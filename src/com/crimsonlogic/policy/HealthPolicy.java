package com.crimsonlogic.policy;

import com.crimsonlogic.entity.abstracts.Policy;

import java.time.LocalDate;
import java.util.Objects;
public class HealthPolicy extends Policy {

    private String diseaseCoverage;
    private int ageLimit;

    // Default Constructor

    public HealthPolicy() {
        super();
    }

    // Constructor used from PolicyMenu

    public HealthPolicy(
            String policyNumber,
            String policyType,
            double premiumAmount,
            double coverageAmount,
            LocalDate issueDate,
            LocalDate expiryDate,
            String status,
            String customerId,
            String agentId) {

        super(
                policyNumber,
                policyType,
                premiumAmount,
                coverageAmount,
                issueDate,
                expiryDate,
                status,
                customerId,
                agentId
        );

    }


    // Constructor with Health Details

    public HealthPolicy(
            String policyNumber,
            String policyType,
            double premiumAmount,
            double coverageAmount,
            LocalDate issueDate,
            LocalDate expiryDate,
            String status,
            String customerId,
            String agentId,
            String diseaseCoverage,
            int ageLimit) {

        super(
                policyNumber,
                policyType,
                premiumAmount,
                coverageAmount,
                issueDate,
                expiryDate,
                status,
                customerId,
                agentId
        );

        this.diseaseCoverage = diseaseCoverage;
        this.ageLimit = ageLimit;
    }

    public String getDiseaseCoverage() {
        return diseaseCoverage;
    }

    public void setDiseaseCoverage(String diseaseCoverage) {
        this.diseaseCoverage = diseaseCoverage;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    public void setAgeLimit(int ageLimit) {
        this.ageLimit = ageLimit;
    }

    @Override
    public double calculatePremium() {
        return getPremiumAmount() + 500;
    }

    @Override
    public String toString() {

        return "HealthPolicy{" +
                "policyNumber='" + getPolicyNumber() + '\'' +
                ", policyType='" + getPolicyType() + '\'' +
                ", premiumAmount=" + getPremiumAmount() +
                ", coverageAmount=" + getCoverageAmount() +
                ", issueDate=" + getIssueDate() +
                ", expiryDate=" + getExpiryDate() +
                ", status='" + getStatus() + '\'' +
                ", diseaseCoverage='" + diseaseCoverage + '\'' +
                ", ageLimit=" + ageLimit +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;

        if(!(obj instanceof HealthPolicy))
            return false;

        HealthPolicy other = (HealthPolicy) obj;

        return Objects.equals(
                getPolicyNumber(),
                other.getPolicyNumber()
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                getPolicyNumber()
        );
    }

}