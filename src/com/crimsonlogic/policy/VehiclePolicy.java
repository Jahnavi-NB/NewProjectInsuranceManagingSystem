package com.crimsonlogic.policy;

import com.crimsonlogic.entity.abstracts.Policy;

import java.time.LocalDate;
import java.util.Objects;

public class VehiclePolicy extends Policy {
    private String vehicleNumber;
    private String vehicleType;
    private int vehicleAge;
    // Default Constructor

    public VehiclePolicy() {
        super();
    }

    // Constructor used from PolicyMenu

    public VehiclePolicy(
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

    // Constructor with Vehicle Details
    public VehiclePolicy(
            String policyNumber,
            String policyType,
            double premiumAmount,
            double coverageAmount,
            LocalDate issueDate,
            LocalDate expiryDate,
            String status,
            String customerId,
            String agentId,
            String vehicleNumber,
            String vehicleType,
            int vehicleAge) {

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

        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.vehicleAge = vehicleAge;
    }


    // Getters and Setters
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getVehicleAge() {
        return vehicleAge;
    }

    public void setVehicleAge(int vehicleAge) {
        this.vehicleAge = vehicleAge;
    }

    // Premium Calculation

    @Override
    public double calculatePremium() {
        double extraCharge;

        if(vehicleAge <= 5) {
            extraCharge = 1000;
        }

        else if(vehicleAge <= 10) {
            extraCharge = 2000;
        }
        else {
            extraCharge = 3000;
        }

        return getPremiumAmount() + extraCharge;
    }


    // Display Details

    @Override
    public String toString() {

        return "VehiclePolicy{" +
                "policyNumber='" + getPolicyNumber() + '\'' +
                ", policyType='" + getPolicyType() + '\'' +
                ", premiumAmount=" + getPremiumAmount() +
                ", coverageAmount=" + getCoverageAmount() +
                ", issueDate=" + getIssueDate() +
                ", expiryDate=" + getExpiryDate() +
                ", status='" + getStatus() + '\'' +
                ", customerId='" + getCustomerId() + '\'' +
                ", agentId='" + getAgentId() + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", vehicleAge=" + vehicleAge +
                '}';
    }
    // Equals

    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;

        if(!(obj instanceof VehiclePolicy))
            return false;

        VehiclePolicy other = (VehiclePolicy)obj;
        return Objects.equals(
                getPolicyNumber(),
                other.getPolicyNumber()
        );
    }

    // HashCode

    @Override
    public int hashCode() {
        return Objects.hash(
                getPolicyNumber()
        );
    }

}