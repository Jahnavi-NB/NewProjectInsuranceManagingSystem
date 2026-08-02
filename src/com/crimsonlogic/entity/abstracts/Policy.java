package com.crimsonlogic.entity.abstracts;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Policy implements Comparable<Policy> {
    private String policyNumber;
    private String policyType;
    private double premiumAmount;
    private double coverageAmount;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String status;
    private String customerId;
    private String agentId;


    // Default Constructor
    public Policy() {
    }

    // Parameterized Constructor
    public Policy(
            String policyNumber,
            String policyType,
            double premiumAmount,
            double coverageAmount,
            LocalDate issueDate,
            LocalDate expiryDate,
            String status,
            String customerId,
            String agentId) {

        this.policyNumber = policyNumber;
        this.policyType = policyType;
        this.premiumAmount = premiumAmount;
        this.coverageAmount = coverageAmount;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.status = status;
        this.customerId = customerId;
        this.agentId = agentId;

    }


    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(double coverageAmount) {
        this.coverageAmount = coverageAmount;
    }


    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    // Comparable - Sort by Premium

    @Override
    public int compareTo(Policy other) {
        return Double.compare(
                this.premiumAmount,
                other.premiumAmount
        );
    }

    // Each child policy implements premium calculation

    public abstract double calculatePremium();

    @Override
    public String toString() {
        return "Policy{" +
                "policyNumber='" + policyNumber + '\'' +
                ", policyType='" + policyType + '\'' +
                ", premiumAmount=" + premiumAmount +
                ", coverageAmount=" + coverageAmount +
                ", issueDate=" + issueDate +
                ", expiryDate=" + expiryDate +
                ", status='" + status + '\'' +
                ", customerId='" + customerId + '\'' +
                ", agentId='" + agentId + '\'' +
                '}';

    }



    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(!(obj instanceof Policy))
            return false;

        Policy policy = (Policy)obj;

        return Objects.equals(
                policyNumber,
                policy.policyNumber
        );

    }

    @Override
    public int hashCode() {
        return Objects.hash(
                policyNumber
        );
    }


}