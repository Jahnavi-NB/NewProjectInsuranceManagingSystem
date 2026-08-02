package com.crimsonlogic.policy;

import com.crimsonlogic.entity.abstracts.Policy;

import java.time.LocalDate;
import java.util.Objects;

public class LifePolicy extends Policy {

    private String nomineeName;
    private int policyTerm;

    // Default Constructor

    public LifePolicy() {
        super();
    }
    // Constructor used from PolicyMenu

    public LifePolicy(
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

    // Constructor with Life Details

    public LifePolicy(
            String policyNumber,
            String policyType,
            double premiumAmount,
            double coverageAmount,
            LocalDate issueDate,
            LocalDate expiryDate,
            String status,
            String customerId,
            String agentId,
            String nomineeName,
            int policyTerm) {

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
        this.nomineeName = nomineeName;
        this.policyTerm = policyTerm;
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public int getPolicyTerm() {
        return policyTerm;

    }

    public void setPolicyTerm(int policyTerm) {
        this.policyTerm = policyTerm;
    }

    @Override
    public double calculatePremium() {
        return getPremiumAmount() + 1000;
    }

    @Override
    public String toString() {

        return "LifePolicy{" +
                "policyNumber='" + getPolicyNumber() + '\'' +
                ", policyType='" + getPolicyType() + '\'' +
                ", premiumAmount=" + getPremiumAmount() +
                ", coverageAmount=" + getCoverageAmount() +
                ", issueDate=" + getIssueDate() +
                ", expiryDate=" + getExpiryDate() +
                ", status='" + getStatus() + '\'' +
                ", nomineeName='" + nomineeName + '\'' +
                ", policyTerm=" + policyTerm +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;
        if(!(obj instanceof LifePolicy))
            return false;

        LifePolicy other = (LifePolicy) obj;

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