package com.crimsonlogic.helpermenu;

import com.crimsonlogic.entity.Claim;
import com.crimsonlogic.entity.Customer;
import com.crimsonlogic.entity.Payment;
import com.crimsonlogic.entity.abstracts.Policy;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class StreamReport {

    private List<Policy> policies;
    private List<Claim> claims;
    private List<Payment> payments;
    private List<Customer> customers;

    public StreamReport(
            Collection<Policy> policies,
            List<Claim> claims,
            Collection<Payment> payments,
            Collection<Customer> customers) {

        this.policies = new ArrayList<>(policies);
        this.claims = new ArrayList<>(claims);
        this.payments = new ArrayList<>(payments);
        this.customers = new ArrayList<>(customers);

    }

    // Refresh latest data

    public void refreshData(
            Collection<Policy> policies,
            Collection<Claim> claims,
            Collection<Payment> payments,
            Collection<Customer> customers){

        this.policies = new ArrayList<>(policies);
        this.claims = new ArrayList<>(claims);
        this.payments = new ArrayList<>(payments);
        this.customers = new ArrayList<>(customers);

    }

    //1. Active Policies

    public void activePolicies(){

        System.out.println("\n          ACTIVE POLICIES            ");


        if(policies.isEmpty()){
            System.out.println("No Policies Available");
            return;

        }
        policies.stream()
                .filter(p -> p.getStatus()!=null &&
                        p.getStatus()
                                .equalsIgnoreCase("ACTIVE"))
                .forEach(System.out::println);

    }

    //2. Pending Claims

    public void pendingClaims(){

        System.out.println("\n          PENDING CLAIMS             ");

        if(claims.isEmpty()){
            System.out.println("No Claims Available");
            return;
        }

        claims.stream().filter(c ->
                        c.getClaimStatus()!=null &&
                                c.getClaimStatus()
                                        .equalsIgnoreCase("PENDING"))
                .forEach(System.out::println);
    }

    //3. Filter Claims By Policy Type

    public void filterPolicyType(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Policy Type : ");
        String type = sc.nextLine();
        System.out.println("\n          "
                + type + " CLAIMS          ");

        claims.stream()
                .filter(c ->
                        c.getPolicyType()!=null &&
                                c.getPolicyType()
                                        .equalsIgnoreCase(type))
                .forEach(System.out::println);

    }


    public void rejectedClaims(){
        System.out.println("\n       REJECTED CLAIMS        ");

        claims.stream()
                .filter(c ->
                        c.getClaimStatus()
                                .equalsIgnoreCase("REJECTED"))
                .forEach(System.out::println);

    }

    public void sortPoliciesByPremium(){
        System.out.println("\n       POLICIES SORTED BY PREMIUM         ");

        policies.stream()
                .sorted(
                        Comparator.comparingDouble(
                                Policy::getPremiumAmount))
                .forEach(System.out::println);

    }

    public void sortClaimsByAmount(){
        System.out.println("\n      CLAIMS SORTED BY AMOUNT         ");
        claims.stream()
                .sorted(
                        Comparator.comparingDouble(
                                Claim::getClaimAmount))
                .forEach(System.out::println);

    }
    public void topFiveHighestClaims(){
        System.out.println("\n       TOP 5 HIGHEST CLAIMS       ");

        claims.stream()
                .sorted(
                        Comparator.comparingDouble(
                                        Claim::getClaimAmount)
                                .reversed())
                .limit(5)
                .forEach(System.out::println);

    }

    public void highestPremiumPolicy(){
        System.out.println(
                "\n          HIGHEST PREMIUM POLICY ");

        Policy policy =
                policies.stream()
                        .max(
                                Comparator.comparingDouble(
                                        Policy::getPremiumAmount))
                        .orElse(null);

        if(policy != null)
            System.out.println(policy);
        else
            System.out.println("No Policy Found");

    }

    public void lowestPremiumPolicy(){
        System.out.println("\n          LOWEST PREMIUM POLICY       ");

        Policy policy =
                policies.stream()
                        .min(
                                Comparator.comparingDouble(
                                        Policy::getPremiumAmount))
                        .orElse(null);

        if(policy != null)
            System.out.println(policy);
        else
            System.out.println("No Policy Found");

    }

    public void totalPremiumCollected(){
        System.out.println("\n TOTAL PREMIUM COLLECTION");

        double total =
                payments.stream().filter(
                                Payment::isPaymentStatus)
                        .mapToDouble(
                                Payment::getAmount)
                        .sum();

        System.out.println("Total Premium Collection : " + total);

    }

    public void totalClaimsPaid(){

        System.out.println("\n         TOTAL CLAIMS PAID ");

        double total =
                claims.stream()
                        .filter(c ->
                                c.getClaimStatus()
                                        .equalsIgnoreCase("APPROVED"))
                        .mapToDouble(
                                Claim::getClaimAmount)
                        .sum();

        System.out.println("Total Claims Paid : " + total);

    }

    public void totalCompanyRevenue(){
        System.out.println("\n          COMPANY REVENUE   ");

        double premium =
                payments.stream()
                        .filter(
                                Payment::isPaymentStatus)
                        .mapToDouble(
                                Payment::getAmount)
                        .sum();

        double claimsPaid =
                claims.stream()
                        .filter(c ->
                                c.getClaimStatus()
                                        .equalsIgnoreCase("APPROVED"))
                        .mapToDouble(
                                Claim::getClaimAmount)
                        .sum();


        double revenue = premium - claimsPaid;

        System.out.println("Total Premium : " + premium);

        System.out.println("Total Claims Paid : " + claimsPaid);

        System.out.println("Company Revenue : " + revenue);

    }
    public void groupPoliciesByType(){

        System.out.println("\n       POLICY TYPE GROUP      ");

        Map<String,List<Policy>> result =
                policies.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Policy::getPolicyType));

        result.forEach((type,list)->{
            System.out.println("\nPolicy Type : " + type);
            list.forEach(
                    System.out::println);

        });

    }

    //14. Group Customers By City

    public void groupCustomerCity(){
        System.out.println("\n          CUSTOMER CITY REPORT       ");

        if(customers.isEmpty()){
            System.out.println("No Customers Available");
            return;
        }

        Map<String,List<Customer>> result =
                customers.stream()
                        .filter(c -> c.getCity()!=null)
                        .collect(
                                Collectors.groupingBy(
                                        Customer::getCity
                                )
                        );

        result.forEach((city,list)->{
            System.out.println("\nCity : " + city);
            list.forEach(System.out::println);
        });

    }
    public void groupClaimsByStatus(){

        System.out.println("\n       CLAIM STATUS GROUP             ");

        Map<String,List<Claim>> result =
                claims.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Claim::getClaimStatus));

        result.forEach((status,list)->{
            System.out.println("\nStatus : " + status);
            list.forEach(System.out::println);

        });

    }

    public void countClaimsPerPolicy(){

        System.out.println("\n       CLAIM COUNT PER POLICY         ");

        Map<String,Long> result =
                claims.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Claim::getPolicyNumber,
                                        Collectors.counting()));

        result.forEach((policy,count)->{
            System.out.println("Policy : " + policy
                    + " Claims : " + count);
        });

    }

    //17. Count Policies Per Agent

    public void countPoliciesPerAgent(){

        System.out.println("\n       POLICY COUNT PER AGENT     ");

        policies.stream()
                .collect(
                        Collectors.groupingBy(
                                Policy::getAgentId,
                                Collectors.counting()
                        ))
                .forEach(
                        (agent,count)->
                                System.out.println(
                                        agent+" : "+count)
                );

    }
    public void customerWithHighestClaim(){

        System.out.println("\n           HIGHEST CLAIM CUSTOMER         ");

        Claim claim = claims.stream()
                .max(
                        Comparator.comparingDouble(
                                Claim::getClaimAmount))
                .orElse(null);

        if(claim != null)
            System.out.println(claim);
        else
            System.out.println("No Claims Found");

    }


    public void agentWithMostPolicies(){

        System.out.println("\n          AGENT WITH MOST POLICIES        ");

        Map.Entry<String,Long> result =
                policies.stream()
                        .collect(
                                Collectors.groupingBy(
                                        Policy::getAgentId,
                                        Collectors.counting()))
                        .entrySet()
                        .stream()
                        .max(
                                Map.Entry.comparingByValue())
                        .orElse(null);

        if(result != null){
            System.out.println("Agent : " + result.getKey());
            System.out.println("Policies : "+ result.getValue());
        }
        else{
            System.out.println("No Agent Found");

        }

    }


    //20. Distinct Policy Types
    public void distinctPolicyTypes(){

        System.out.println("\n             DISTINCT POLICY TYPES   ");

        policies.stream()
                .map(Policy::getPolicyType)
                .distinct()
                .forEach(System.out::println);


    }

    //21. Distinct Cities

    public void distinctCities(){

        System.out.println("\n      DISTINCT CITIES     ");

        customers.stream()
                .map(Customer::getCity)
                .filter(Objects::nonNull)
                .distinct()
                .forEach(System.out::println);
    }

    public void latestClaim(){
        System.out.println("\n          LATEST CLAIM       ");
        Claim latest = claims.stream().max(
                        Comparator.comparing(
                                Claim::getClaimDate))
                .orElse(null);

        if(latest != null)
            System.out.println(latest);

        else
            System.out.println("No Claims Found");

    }

    public void earliestPolicy(){

        System.out.println("\n              EARLIEST POLICY        ");

        Policy policy = policies.stream()
                .min(
                        Comparator.comparing(
                                Policy::getIssueDate))
                .orElse(null);

        if(policy != null)
            System.out.println(policy);
        else
            System.out.println(
                    "No Policies Found");

    }

    //24. Expired Policies

    public void expiredPolicies(){
        System.out.println("\n         EXPIRED POLICIES     ");

        policies.stream()
                .filter(p ->
                        p.getExpiryDate()!=null &&
                                p.getExpiryDate()
                                        .isBefore(LocalDate.now()))
                .forEach(System.out::println);
    }

    public void overduePremiumPayments(){

        System.out.println("\n          OVERDUE PAYMENTS        ");

        payments.stream()
                .filter(p ->
                        !p.isPaymentStatus())
                .forEach(System.out::println);

    }

    public void partitionClaims(){

        System.out.println("\n          CLAIM PARTITION        ");

        Map<Boolean,List<Claim>> result =
                claims.stream()
                        .collect(
                                Collectors.partitioningBy(
                                        c ->
                                                c.getClaimStatus()
                                                        .equalsIgnoreCase("APPROVED")
                                ));

        System.out.println("\nAPPROVED CLAIMS");
        result.get(true).forEach(System.out::println);
        System.out.println("\nREJECTED/PENDING CLAIMS");
        result.get(false).forEach(System.out::println);

    }

    public void joinPolicyNumbers(){

        System.out.println("\n         POLICY NUMBERS      ");

        String result = policies.stream()
                .map(Policy::getPolicyNumber)
                .collect(
                        Collectors.joining(", "));

        System.out.println(result);

    }

    public void premiumStatistics(){

        System.out.println("\n          PREMIUM STATISTICS");

        DoubleSummaryStatistics stats =
                policies.stream()
                        .mapToDouble(
                                Policy::getPremiumAmount)
                        .summaryStatistics();

        System.out.println("Total Policies : " + stats.getCount());

        System.out.println("Total Premium : " + stats.getSum());

        System.out.println("Average Premium : " + stats.getAverage());

        System.out.println("Highest Premium : " + stats.getMax());

        System.out.println("Lowest Premium : " + stats.getMin());

    }

    public void fraudClaimCheck(){

        System.out.println("\n           FRAUD CLAIM CHECK");

        boolean result = claims.stream()
                .anyMatch(
                        c -> c.getClaimStatus()
                                .equalsIgnoreCase("FRAUD"));

        if(result)
            System.out.println("Fraud Claim Found");
        else
            System.out.println("No Fraud Claim Found");
    }

    public void allPremiumPaid(){

        System.out.println("\n       PREMIUM PAYMENT STATUS ");

        boolean result = payments.stream()
                .allMatch(Payment::isPaymentStatus);

        if(result)
            System.out.println("All Premiums Paid");
        else
            System.out.println("Pending Premium Payments Available");

    }

    public void flatMapClaimDocuments(){

        System.out.println("\n         CLAIM DOCUMENTS     ");

        claims.stream()
                .filter(c ->c.getClaimDocuments() != null)
                .flatMap(c -> c.getClaimDocuments()
                        .stream())
                .forEach(System.out::println);

    }

    public void immutablePolicyList(){

        System.out.println("\n      IMMUTABLE POLICY LIST ");

        List<Policy> immutablePolicies =
                policies.stream()
                        .collect(Collectors.toUnmodifiableList());

        immutablePolicies.forEach(System.out::println);

    }

    public void optionalPolicySearch(String policyNumber){

        System.out.println("\n          POLICY SEARCH  ");

        Optional<Policy> result = policies.stream()
                .filter(p ->
                        p.getPolicyNumber()
                                .equalsIgnoreCase(policyNumber))
                .findFirst();

        result.ifPresentOrElse(
                System.out::println, () ->
                        System.out.println("Policy Not Found")
        );

    }

    public void policyWiseClaimTotal(){

        System.out.println("\n          POLICY WISE CLAIM TOTAL        ");

        Map<String,Double> result = claims.stream()
                .collect(Collectors.groupingBy(
                                Claim::getPolicyNumber,
                                Collectors.summingDouble(
                                        Claim::getClaimAmount)
                        )
                );
        result.forEach((policy,total)->{
            System.out.println("Policy Number : " + policy
                    + " Total Claim : " + total);
        });

    }
    public void compareSequentialParallel(){

        System.out.println("\n          STREAM PERFORMANCE     ");

        long startSequential = System.currentTimeMillis();

        claims.stream()
                .map(c -> c.getClaimAmount() * 2.10)
                .forEach(amount -> {});

        long endSequential = System.currentTimeMillis();
        long sequentialTime = endSequential - startSequential;
        long startParallel = System.currentTimeMillis();

        claims.parallelStream()
                .map(c -> c.getClaimAmount() * 1.10)
                .forEach(amount -> {});

        long endParallel = System.currentTimeMillis();
        long parallelTime = endParallel - startParallel;

        System.out.println("Sequential Stream Time : " + sequentialTime + " ms");
        System.out.println("Parallel Stream Time : " + parallelTime + " ms");

    }
}