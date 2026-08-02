package com.crimsonlogic.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Premium {

    private String premiumId;
    private String policyNumber;
    private double amount;
    private LocalDate dueDate;
    private LocalDate paidDate;
    private String paymentStatus;

    public Premium() {
    }

    public Premium(String premiumId, String policyNumber,
                   double amount, LocalDate dueDate,
                   LocalDate paidDate, String paymentStatus) {

        this.premiumId = premiumId;
        this.policyNumber = policyNumber;
        this.amount = amount;
        this.dueDate = dueDate;
        this.paidDate = paidDate;
        this.paymentStatus = paymentStatus;
    }

    public String getPremiumId() {
        return premiumId;
    }

    public void setPremiumId(String premiumId) {
        this.premiumId = premiumId;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getPaidDate() {
        return paidDate;
    }

    public void setPaidDate(LocalDate paidDate) {
        this.paidDate = paidDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Premium{" +
                "premiumId='" + premiumId + '\'' +
                ", policyNumber='" + policyNumber + '\'' +
                ", amount=" + amount +
                ", dueDate=" + dueDate +
                ", paidDate=" + paidDate +
                ", paymentStatus='" + paymentStatus + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Premium)) return false;
        Premium premium = (Premium) obj;
        return premiumId.equals(premium.premiumId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(premiumId);
    }
}