package com.crimsonlogic.service.functionalservices;

import com.crimsonlogic.entity.Payment;

import java.util.List;

public interface PaymentService {

    // Add Payment
    boolean addPayment(Payment payment) throws Exception;

    // Get All Payments
    List<Payment> getAllPayments();

    // Find Payment By Policy Number
    List<Payment> findByPolicyNumber(String policyNumber);

    // Total Premium Collection
    double totalPaymentAmount();

}