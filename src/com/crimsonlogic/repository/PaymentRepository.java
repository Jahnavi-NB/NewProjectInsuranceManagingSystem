package com.crimsonlogic.repository;

import com.crimsonlogic.entity.Payment;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PaymentRepository {
    private final List<Payment> paymentList = new ArrayList<>();

    public boolean addPayment(Payment payment){

        for(Payment p : paymentList){
            if(p.getPaymentId()
                    .equals(payment.getPaymentId())){
                return false;
            }
        }
        paymentList.add(payment);
        return true;
    }

    public Optional<Payment> getPayment(String paymentId){
        return paymentList
                .stream()
                .filter(p -> p.getPaymentId()
                        .equals(paymentId)).findFirst();
    }

    public boolean updatePayment(Payment payment){

        for(int i = 0; i < paymentList.size(); i++){
            if(paymentList.get(i)
                    .getPaymentId()
                    .equals(payment.getPaymentId())){
                paymentList.set(i, payment);
                return true;
            }
        }
        return false;
    }

    public boolean deletePayment(String paymentId){
        return paymentList.removeIf(
                p -> p.getPaymentId()
                        .equals(paymentId));
    }

    public List<Payment> getAllPayments(){
        return paymentList;
    }

    public int count(){
        return paymentList.size();
    }

    public List<Payment> findByPolicyNumber(String policyNumber){
        return paymentList
                .stream()
                .filter(payment ->
                        policyNumber.equals(
                                payment.getPolicyNumber()))
                .collect(Collectors.toList());
    }

}