package com.crimsonlogic.entity;

import com.crimsonlogic.exception.InvalidPaymentAmountException;
import com.crimsonlogic.exception.PaymentFailedException;

import java.time.LocalDate;
import java.util.Objects;

public class Payment {
    private String paymentId;
    private String claimId;
    private double amount;
    private LocalDate paymentDate;
    private String paymentMode;
    private boolean paymentStatus;
    private String policyNumber;

    // Default Constructor
    public Payment() {

    }


    // Parameterized Constructor

    public Payment(
            String paymentId,
            String claimId,
            double amount,
            LocalDate paymentDate,
            String paymentMode,
            boolean paymentStatus,
            String policyNumber) {

        this.paymentId = paymentId;
        this.claimId = claimId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
        this.policyNumber = policyNumber;

    }


    // Getters and Setters

    public String getPaymentId() {
        return paymentId;

    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;

    }


    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }


    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public boolean isPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(boolean paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    // USER DEFINED EXCEPTION 1
    // Validate Payment Amount


    public void validateAmount() throws InvalidPaymentAmountException {

        if(amount <= 0) {
            throw new InvalidPaymentAmountException(
                    "Payment amount must be greater than zero"
            );
        }
    }


    // USER DEFINED EXCEPTION 2
    // Validate Payment Status
    public void validatePayment() throws PaymentFailedException {

        if(!paymentStatus) {
            throw new PaymentFailedException(
                    "Payment Failed. Please try again"
            );
        }
    }

    @Override
    public String toString() {

        return "Payment{" +
                "paymentId='" + paymentId + '\'' +
                ", claimId='" + claimId + '\'' +
                ", amount=" + amount +
                ", paymentDate=" + paymentDate +
                ", paymentMode='" + paymentMode + '\'' +
                ", paymentStatus=" + paymentStatus +
                ", policyNumber='" + policyNumber + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {

        if(this == obj)
            return true;

        if(!(obj instanceof Payment))
            return false;

        Payment payment = (Payment)obj;
        return Objects.equals(
                paymentId,
                payment.paymentId
        );

    }

    @Override
    public int hashCode() {
        return Objects.hash(paymentId);
    }

}