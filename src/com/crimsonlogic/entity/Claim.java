package com.crimsonlogic.entity;

import com.crimsonlogic.exception.InvalidClaimAmountException;
import com.crimsonlogic.exception.InvalidClaimStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Claim implements Comparable<Claim> {
    private String policyType;
    private List<String> claimDocuments;
    private String claimId;
    private String policyNumber;
    private String customerId;
    private double claimAmount;
    private LocalDate claimDate;
    private String claimStatus;
    private String priority;
    private String documentStatus;

    // Default Constructor
    public Claim(){

    }

    // Constructor used in ClaimMenu
    public Claim(
            String claimId,
            String policyNumber,
            String customerId,
            double claimAmount,
            LocalDate claimDate,
            String claimStatus,
            String priority) {

        this.claimId = claimId;
        this.policyNumber = policyNumber;
        this.customerId = customerId;
        this.claimAmount = claimAmount;
        this.claimDate = claimDate;
        this.claimStatus = claimStatus;
        this.priority = priority;
        this.documentStatus = "NOT_SUBMITTED";

    }


//    public Claim(
//            String policyType,
//            List<String> claimDocuments,
//            String claimId,
//            String policyNumber,
//            String customerId,
//            double claimAmount,
//            LocalDate claimDate,
//            String claimStatus,
//            String priority,
//            String documentStatus) {
//
//        this.policyType = policyType;
//        this.claimDocuments = claimDocuments;
//        this.claimId = claimId;
//        this.policyNumber = policyNumber;
//        this.customerId = customerId;
//        this.claimAmount = claimAmount;
//        this.claimDate = claimDate;
//        this.claimStatus = claimStatus;
//        this.priority = priority;
//        this.documentStatus = documentStatus;
//
//    }

    // Getters and Setters

    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public List<String> getClaimDocuments() {
        return claimDocuments;
    }

    public void setClaimDocuments(List<String> claimDocuments) {
        this.claimDocuments = claimDocuments;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public double getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(double claimAmount) {
        this.claimAmount = claimAmount;
    }

    public LocalDate getClaimDate() {
        return claimDate;
    }

    public void setClaimDate(LocalDate claimDate) {
        this.claimDate = claimDate;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDocumentStatus() {
        return documentStatus;
    }

    public void setDocumentStatus(String documentStatus) {
        this.documentStatus = documentStatus;
    }

    // USER DEFINED EXCEPTION 1
    // Claim Amount Validation


    public void validateClaimAmount()
            throws InvalidClaimAmountException {

        if(claimAmount <= 0 ) {

            throw new InvalidClaimAmountException(
                    "Claim Amount must be greater than zero and less than the premium amount");
        }

    }

    // USER DEFINED EXCEPTION 2
    // Claim Status Validation
    public void validateClaimStatus()
            throws InvalidClaimStatusException {

        if(claimStatus == null ||
                (!claimStatus.equalsIgnoreCase("PENDING")
                        &&
                        !claimStatus.equalsIgnoreCase("APPROVED")
                        &&
                        !claimStatus.equalsIgnoreCase("REJECTED")
                        &&
                        !claimStatus.equalsIgnoreCase("UNDER_REVIEW"))) {

            throw new InvalidClaimStatusException(
                    "Invalid Claim Status");

        }

    }

    @Override
    public int compareTo(Claim other) {

        return Double.compare(
                other.claimAmount,
                this.claimAmount
        );

    }

    @Override
    public String toString() {
        return "Claim{" +
                "claimId='" + claimId + '\'' +
                ", policyNumber='" + policyNumber + '\'' +
                ", customerId='" + customerId + '\'' +
                ", claimAmount=" + claimAmount +
                ", claimDate=" + claimDate +
                ", claimStatus='" + claimStatus + '\'' +
                ", priority='" + priority + '\'' +
                ", documentStatus='" + documentStatus + '\'' +
                ", policyType='" + policyType + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(!(obj instanceof Claim))
            return false;

        Claim claim = (Claim)obj;

        return Objects.equals(
                claimId, claim.claimId);

    }

    @Override
    public int hashCode() {
        return Objects.hash(claimId);

    }

}