package com.crimsonlogic.helpermenu;

import com.crimsonlogic.entity.Payment;
import com.crimsonlogic.entity.abstracts.Policy;
import com.crimsonlogic.service.functionalservices.PaymentService;
import com.crimsonlogic.service.functionalservices.PolicyService;

import java.time.LocalDate;
import java.util.Scanner;

public class PaymentMenu {
    private final PaymentService paymentService;
    private final PolicyService policyService;
    private final Scanner sc;
    public PaymentMenu(
            PaymentService paymentService,
            PolicyService policyService) {


        this.paymentService = paymentService;
        this.policyService = policyService;
        this.sc = new Scanner(System.in);

    }

    public void showMenu() {

        int choice;

        do {

            System.out.println();

            System.out.println("========== PAYMENT MENU ==========");
            System.out.println("1. Pay Premium");
            System.out.println("2. View Payments");
            System.out.println("3. Search Payment");
            System.out.println("4. Total Premium Collection");
            System.out.println("5. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    payPremium();
                    break;

                case 2:
                    paymentService.getAllPayments().forEach(System.out::println);
                    break;

                case 3:
                    searchPayment();
                    break;

                case 4:
                    System.out.println("Total Collection : $" +
                            paymentService.totalPaymentAmount());
                    break;

                case 5:
                    System.out.println("Returning to Main Menu");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        }while(choice != 5);

    }

    private void payPremium() {
        sc.nextLine();

        System.out.print("Enter Policy Number : ");
        String policyNumber = sc.nextLine();

        Policy policy = policyService
                .getPolicy(policyNumber)
                .orElse(null);

        if (policy == null) {
            System.out.println("Policy Not Found");
            return;
        }

        System.out.println("\nPolicy Details");
        System.out.println(policy);

        System.out.println("Premium Amount : $" + policy.getPremiumAmount());
        System.out.print("Confirm Payment (Y/N) : ");

        String confirm = sc.nextLine();

        Payment payment = new Payment();
        payment.setPaymentId(String.valueOf(System.currentTimeMillis()));
        payment.setPolicyNumber(policy.getPolicyNumber());
        payment.setAmount(policy.getPremiumAmount());
        payment.setPaymentDate(LocalDate.now());

        try {

            if (confirm.equalsIgnoreCase("Y")) {

                // Paid payment
                payment.setPaymentStatus(true);

                paymentService.addPayment(payment);

                policy.setStatus("ACTIVE");
                policyService.updatePolicy(policy);

                System.out.println("Payment Successful");
                System.out.println("Policy Activated");

            } else {

                // Payment cancelled
                payment.setPaymentStatus(false);

                paymentService.addPayment(payment);

                System.out.println("Payment Pending");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private void searchPayment() {
        sc.nextLine();
        System.out.print("Enter Policy Number : ");

        String policyNumber = sc.nextLine();

        paymentService
                .findByPolicyNumber(policyNumber)
                .forEach(System.out::println);
    }

}