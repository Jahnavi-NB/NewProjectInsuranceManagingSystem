package com.crimsonlogic.helpermenu;

import com.crimsonlogic.entity.abstracts.Policy;
import com.crimsonlogic.policy.HealthPolicy;
import com.crimsonlogic.policy.LifePolicy;
import com.crimsonlogic.policy.VehiclePolicy;
import com.crimsonlogic.service.functionalservices.CustomerService;
import com.crimsonlogic.service.functionalservices.PolicyService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class PolicyMenu {

    private final PolicyService policyService;
    private final CustomerService customerService;
    Scanner sc ;

    public PolicyMenu(
            PolicyService policyService,
            CustomerService customerService) {

        this.policyService = policyService;
        this.customerService = customerService;
        this.sc = new Scanner(System.in);
    }

    public void showMenu() {
        int choice;

        do {
            System.out.println();
            System.out.println("========== POLICY MENU ==========");
            System.out.println("1. Buy Policy");
            System.out.println("2. View All Policies");
            System.out.println("3. View Active Policies");
            System.out.println("4. Search Policy");
            System.out.println("5. Update Policy");
            System.out.println("6. Delete Policy");
            System.out.println("7. Back");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    buyPolicy();
                    break;

                case 2:
                    viewPolicies();
                    break;

                case 3:
                    viewActivePolicies();
                    break;

                case 4:
                    searchPolicy();
                    break;

                case 5:
                    updatePolicy();
                    break;

                case 6:
                    deletePolicy();
                    break;

                case 7:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        }while(choice != 7);

    }

    private void buyPolicy() {
        sc.nextLine();
        System.out.print("Enter Customer ID : ");

        String customerId = sc.nextLine();
        try {
            if(customerService
                    .findCustomer(customerId)
                    .isEmpty()) {
                System.out.println("Customer Not Found");
                return;
            }
        }
        catch(NumberFormatException e) {
            System.out.println("Invalid Customer ID");
            return;
        }

        System.out.println();
        System.out.println("Select Policy Type");

        System.out.println("1. Health Policy");
        System.out.println("2. Life Policy");
        System.out.println("3. Vehicle Policy");

        System.out.print("Choice : ");

        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Policy Number : ");

        String policyNumber = sc.nextLine();
        System.out.print("Premium Amount : ");

        double premium = sc.nextDouble();
        System.out.print("Coverage Amount : ");
        double coverage = sc.nextDouble();

        sc.nextLine();
        System.out.print("Agent ID : ");
        String agentId = sc.nextLine();

        Policy policy;

        switch(type) {

            case 1:
                policy = new HealthPolicy(
                        policyNumber,
                        "Health",
                        premium,
                        coverage,
                        LocalDate.now(),
                        LocalDate.now().plusYears(1),
                        "PENDING_PAYMENT",
                        customerId,
                        agentId

                );
                break;

            case 2:

                policy = new LifePolicy(
                        policyNumber,
                        "Life",
                        premium,
                        coverage,
                        LocalDate.now(),
                        LocalDate.now().plusYears(1),
                        "PENDING_PAYMENT",
                        customerId,
                        agentId

                );
                break;

            case 3:

                policy = new VehiclePolicy(
                        policyNumber,
                        "Vehicle",
                        premium,
                        coverage,
                        LocalDate.now(),
                        LocalDate.now().plusYears(1),
                        "PENDING_PAYMENT",
                        customerId,
                        agentId

                );
                break;

            default:

                System.out.println("Invalid Policy Type");
                return;

        }

        if(policyService.addPolicy(policy)) {
            customerService
                    .findCustomer(customerId)
                    .ifPresent(customer ->
                            customer.addPolicy(policy));

            System.out.println();
            System.out.println("Policy Purchased Successfully");
            System.out.println("Payment Status : PENDING_PAYMENT");

        }
        else {
            System.out.println("Policy Already Exists");

        }
    }
    private void viewPolicies() {

        List<Policy> policies = policyService.getAllPolicies();

        if(policies.isEmpty()) {

            System.out.println("No Policies Found");
            return;
        }

        System.out.println();
        System.out.println("========== ALL POLICIES ==========");

        policies.forEach(System.out::println);

    }

    private void viewActivePolicies() {

        List<Policy> policies = policyService.getActivePolicies();

        if(policies.isEmpty()) {
            System.out.println("No Active Policies");
            return;
        }

        System.out.println("========== ACTIVE POLICIES ==========");

        policies.forEach(System.out::println);

    }

    private void searchPolicy() {
        sc.nextLine();

        System.out.print("Enter Policy Number : ");
        String number = sc.nextLine();

        policyService.getPolicy(number)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Policy Not Found")
                );
    }

    private void updatePolicy() {

        sc.nextLine();
        System.out.print("Enter Policy Number : ");
        String number = sc.nextLine();

        policyService.getPolicy(number)
                .ifPresentOrElse(policy -> {
                    System.out.print("New Premium Amount : ");

                    double premium = sc.nextDouble();

                    System.out.print("New Coverage Amount : ");
                    double coverage = sc.nextDouble();

                    policy.setPremiumAmount(premium);

                    policy.setCoverageAmount(coverage);

                    if(policyService.updatePolicy(policy)) {
                        System.out.println("Policy Updated Successfully");
                    }
                    else {
                        System.out.println("Update Failed");
                    }

                },() -> System.out.println("Policy Not Found"));

    }

    private void deletePolicy() {

        sc.nextLine();
        System.out.print("Enter Policy Number : ");

        String number = sc.nextLine();

        if(policyService.deletePolicy(number)) {

            System.out.println("Policy Deleted Successfully");

        }
        else {
            System.out.println("Policy Not Found");

        }
    }

}