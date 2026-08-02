package com.crimsonlogic.helpermenu;


import com.crimsonlogic.service.functionalservices.ClaimService;
import com.crimsonlogic.service.functionalservices.CustomerService;
import com.crimsonlogic.service.functionalservices.PaymentService;
import com.crimsonlogic.service.functionalservices.PolicyService;

import java.util.Scanner;

public class MainMenu {

    private final Scanner sc = new Scanner(System.in);

    private final CustomerMenu customerMenu;
    private final PolicyMenu policyMenu;
    private final PaymentMenu paymentMenu;
    private final ClaimMenu claimMenu;

    private final PolicyService policyService;
    private final ClaimService claimService;
    private final PaymentService paymentService;
    private final CustomerService customerService;

    public MainMenu(
            CustomerMenu customerMenu,
            PolicyMenu policyMenu,
            PaymentMenu paymentMenu,
            ClaimMenu claimMenu,
            PolicyService policyService,
            ClaimService claimService,
            PaymentService paymentService,
            CustomerService customerService
    ){
        this.customerMenu = customerMenu;
        this.policyMenu = policyMenu;
        this.paymentMenu = paymentMenu;
        this.claimMenu = claimMenu;
        this.policyService = policyService;
        this.claimService = claimService;
        this.paymentService = paymentService;
        this.customerService = customerService;
    }
    public void showMenu(){

        int choice;

        do{
            System.out.println();

            System.out.println("                             ");
            System.out.println(" INSURANCE CLAIM MANAGEMENT SYSTEM");
            System.out.println("                                ");

            System.out.println("1. Customer Management");
            System.out.println("2. Policy Management");
            System.out.println("3. Premium Payment");
            System.out.println("4. Claim Management");
            System.out.println("5. Generate Stream API Report");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice){
                case 1:
                    customerMenu.showMenu();
                    break;

                case 2:
                    policyMenu.showMenu();
                    break;

                case 3:
                    paymentMenu.showMenu();
                    break;

                case 4:
                    claimMenu.showMenu();
                    break;

                case 5:
                    StreamReport report = new StreamReport(
                            policyService.getAllPolicies(),
                            claimService.getAllClaims(),
                            paymentService.getAllPayments(),
                            customerService.getAllCustomers()
                    );

                    int reportChoice;

                    do {

                        System.out.println();

                        System.out.println("========== STREAM REPORT MENU ==========");

                        System.out.println("1.  Active Policies");
                        System.out.println("2.  Pending Claims");
                        System.out.println("3.  Filter Claims By Policy Type");
                        System.out.println("4.  Rejected Claims");
                        System.out.println("5.  Sort Policies By Premium");
                        System.out.println("6.  Sort Claims By Amount");
                        System.out.println("7.  Top 5 Highest Claims");
                        System.out.println("8.  Highest Premium Policy");
                        System.out.println("9.  Lowest Premium Policy");
                        System.out.println("10. Total Premium Collection");
                        System.out.println("11. Total Claims Paid");
                        System.out.println("12. Total Company Revenue");
                        System.out.println("13. Group Policies By Type");
                        System.out.println("14. Group Customers By City");
                        System.out.println("15. Group Claims By Status");
                        System.out.println("16. Count Claims Per Policy");
                        System.out.println("17. Count Policies Per Agent");
                        System.out.println("18. Customer With Highest Claim");
                        System.out.println("19. Agent With Most Policies");
                        System.out.println("20. Distinct Policy Types");
                        System.out.println("21. Distinct Cities");
                        System.out.println("22. Latest Claim Submitted");
                        System.out.println("23. Earliest Policy Issued");
                        System.out.println("24. Expired Policies");
                        System.out.println("25. Overdue Premium Payments");
                        System.out.println("26. Partition Approved/Rejected Claims");
                        System.out.println("27. Join Policy Numbers");
                        System.out.println("28. Premium Statistics");
                        System.out.println("29. Fraud Claim Check");
                        System.out.println("30. All Premium Paid");
                        System.out.println("31. FlatMap Claim Documents");
                        System.out.println("32. Immutable Policy List");
                        System.out.println("33. Optional Policy Search");
                        System.out.println("34. Policy Wise Claim Total");
                        System.out.println("35. Sequential vs Parallel Stream");
                        System.out.println("36. Back");

                        System.out.print("Enter Choice : ");

                        reportChoice = sc.nextInt();

                        switch(reportChoice){
                            case 1:
                                report.activePolicies();
                                break;
                            case 2:
                                report.pendingClaims();
                                break;
                            case 3:
                                report.filterPolicyType();
                                break;
                            case 4:
                                report.rejectedClaims();
                                break;
                            case 5:
                                report.sortPoliciesByPremium();
                                break;
                            case 6:
                                report.sortClaimsByAmount();
                                break;
                            case 7:
                                report.topFiveHighestClaims();
                                break;
                            case 8:
                                report.highestPremiumPolicy();
                                break;
                            case 9:
                                report.lowestPremiumPolicy();
                                break;
                            case 10:
                                report.totalPremiumCollected();
                                break;
                            case 11:
                                report.totalClaimsPaid();
                                break;
                            case 12:
                                report.totalCompanyRevenue();
                                break;
                            case 13:
                                report.groupPoliciesByType();
                                break;
                            case 14:
                                report.groupCustomerCity();
                                break;
                            case 15:
                                report.groupClaimsByStatus();
                                break;
                            case 16:
                                report.countClaimsPerPolicy();
                                break;
                            case 17:
                                report.countPoliciesPerAgent();
                                break;
                            case 18:
                                report.customerWithHighestClaim();
                                break;
                            case 19:
                                report.agentWithMostPolicies();
                                break;
                            case 20:
                                report.distinctPolicyTypes();
                                break;
                            case 21:
                                report.distinctCities();
                                break;
                            case 22:
                                report.latestClaim();
                                break;
                            case 23:
                                report.earliestPolicy();
                                break;
                            case 24:
                                report.expiredPolicies();
                                break;
                            case 25:
                                report.overduePremiumPayments();
                                break;
                            case 26:
                                report.partitionClaims();
                                break;
                            case 27:
                                report.joinPolicyNumbers();
                                break;
                            case 28:
                                report.premiumStatistics();
                                break;
                            case 29:
                                report.fraudClaimCheck();
                                break;
                            case 30:
                                report.allPremiumPaid();
                                break;
                            case 31:
                                report.flatMapClaimDocuments();
                                break;
                            case 32:
                                report.immutablePolicyList();
                                break;
                            case 33:
                                sc.nextLine(); // clear buffer
                                System.out.print("Enter Policy Number : ");
                                String policyNumber = sc.nextLine();
                                report.optionalPolicySearch(policyNumber);
                                break;
                            case 34:
                                report.policyWiseClaimTotal();
                                break;
                            case 35:
                                report.compareSequentialParallel();
                                break;
                            case 36:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid Choice");
                        }
                    }while(reportChoice != 36);
                    break;
                case 6:
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }while(choice != 6);
    }
}