package com.crimsonlogic.service.implementation;

import com.crimsonlogic.entity.Payment;
import com.crimsonlogic.exception.InvalidPolicyIdException;
import com.crimsonlogic.repository.PaymentRepository;
import com.crimsonlogic.repository.PolicyRepository;
import com.crimsonlogic.service.functionalservices.PaymentService;

import java.util.List;

public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final PolicyRepository policyRepository ;

    public PaymentServiceImpl(PaymentRepository paymentRepository, PolicyRepository policyRepository) {
        this.paymentRepository = paymentRepository;
        this.policyRepository = policyRepository;
    }

    @Override
    public boolean addPayment(Payment payment)
            throws Exception {

        // Validate Policy ID
        if (!policyRepository.exists(payment.getPolicyNumber())) {
            throw new InvalidPolicyIdException("Invalid Policy ID.");
        }

        // Validate Payment Amount
        payment.validateAmount();

        // Validate Payment Confirmation
        payment.validatePayment();

        // Add Payment
        return paymentRepository.addPayment(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.getAllPayments();
    }

    @Override
    public List<Payment> findByPolicyNumber(String policyNumber) {
        return paymentRepository.findByPolicyNumber(policyNumber);
    }

    @Override
    public double totalPaymentAmount() {
        return paymentRepository.getAllPayments()
                .stream()
                .mapToDouble(Payment::getAmount)
                .sum();
    }
}