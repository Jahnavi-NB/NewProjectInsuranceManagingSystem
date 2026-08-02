package com.crimsonlogic.helpermenu;

import com.crimsonlogic.entity.Claim;
import com.crimsonlogic.service.functionalservices.ClaimService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class ClaimMenu {
    private final ClaimService service;
    private final Scanner sc;

    public ClaimMenu(ClaimService service){
        this.service = service;
        sc = new Scanner(System.in);

    }

    public void showMenu(){
        int choice;
        do{
            System.out.println();
            System.out.println("----- CLAIM MENU -----");
            System.out.println("1. Submit Claim");
            System.out.println("2. View Claims");
            System.out.println("3. Upload Documents");
            System.out.println("4. Approve Claim");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    submitClaim();
                    break;

                case 2:
                    service.getAllClaims()
                            .forEach(System.out::println);
                    break;

                case 3:
                    uploadDocuments();
                    break;

                case 4:
                    approveClaim();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu");
                    break;
                default:
                    System.out.println("Invalid Choice");

            }

        }while(choice != 5);
    }


    private void submitClaim() {

        sc.nextLine();
        System.out.print("Claim ID : ");
        String id = sc.nextLine();

        System.out.print("Policy Type : ");
        String policyType = sc.nextLine();

        System.out.print("Policy ID : ");
        String policyId = sc.nextLine();

        System.out.print("Customer ID : ");
        String customerId = sc.nextLine();

        System.out.print("Claim Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();

        Claim claim = new Claim(
                id,
                policyId,
                customerId,
                amount,
                LocalDate.now(),
                "PENDING",
                "HIGH"
        );

        claim.setPolicyType(policyType);

        claim.setDocumentStatus("NOT_SUBMITTED");


        claim.setClaimDocuments(new ArrayList<>());
        service.addClaim(claim);
        System.out.println("Claim Submitted Successfully");

    }
    private void uploadDocuments(){

        sc.nextLine();
        System.out.print("Enter Claim ID : ");

        String id = sc.nextLine();
        service.getClaim(id).ifPresentOrElse(claim -> {
            System.out.print("Enter Document Name : ");

            String document = sc.nextLine();
            if (claim.getClaimDocuments() == null) {
                claim.setClaimDocuments(new ArrayList<>());
            }

            claim.getClaimDocuments().add(document);
            claim.setDocumentStatus("SUBMITTED");

            claim.setClaimStatus("UNDER_REVIEW");
            service.updateClaim(claim);

            System.out.println("Documents Submitted Successfully");
        }, () -> System.out.println("Claim Not Found"));

    }

    private void approveClaim(){

        sc.nextLine();
        System.out.print("Enter Claim ID : ");
        String id = sc.nextLine();

        service.getClaim(id).ifPresentOrElse(claim -> {

            if (claim.getDocumentStatus()
                    .equalsIgnoreCase("SUBMITTED")) {

                claim.setClaimStatus("APPROVED");
                service.updateClaim(claim);

                System.out.println("Claim Approved Successfully");
            } else {
                System.out.println("Please Submit Documents First");
            }
        }, () -> System.out.println("Claim Not Found"));

    }

}