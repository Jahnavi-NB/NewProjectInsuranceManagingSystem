package com.crimsonlogic.helpermenu;

import com.crimsonlogic.repository.ClaimRepository;
import com.crimsonlogic.repository.CustomerRepository;
import com.crimsonlogic.repository.PaymentRepository;
import com.crimsonlogic.repository.PolicyRepository;
import com.crimsonlogic.service.functionalservices.ClaimService;
import com.crimsonlogic.service.functionalservices.CustomerService;
import com.crimsonlogic.service.functionalservices.PaymentService;
import com.crimsonlogic.service.functionalservices.PolicyService;
import com.crimsonlogic.service.implementation.ClaimServiceImpl;
import com.crimsonlogic.service.implementation.CustomerServiceImpl;
import com.crimsonlogic.service.implementation.PaymentServiceImpl;
import com.crimsonlogic.service.implementation.PolicyServiceImpl;

public class FunctionCallingMenu {

    public void showMenuMethod(){

        CustomerRepository customerRepository = new CustomerRepository();

        PolicyRepository policyRepository = new PolicyRepository();

        PaymentRepository paymentRepository = new PaymentRepository();

        ClaimRepository claimRepository = new ClaimRepository();


        // Service Objects ( interface -> implemetation )

        CustomerService customerService = new CustomerServiceImpl(customerRepository);

        PolicyService policyService = new PolicyServiceImpl(policyRepository);

        PaymentService paymentService = new PaymentServiceImpl(paymentRepository, policyRepository);

        ClaimService claimService = new ClaimServiceImpl(claimRepository);


        // Menu Objects

        CustomerMenu customerMenu = new CustomerMenu(customerService);

        PolicyMenu policyMenu = new PolicyMenu(
                policyService,
                customerService);

        PaymentMenu paymentMenu = new PaymentMenu(
                paymentService,
                policyService);

        ClaimMenu claimMenu = new ClaimMenu(claimService);


        // Stream Report Object

        StreamReport streamReport = new StreamReport(
                policyService.getAllPolicies(),
                claimService.getAllClaims(),
                paymentService.getAllPayments(),
                customerService.getAllCustomers()
        );


        // Main Menu Object

        MainMenu mainMenu = new MainMenu(
                customerMenu,
                policyMenu,
                paymentMenu,
                claimMenu,
                policyService,
                claimService,
                paymentService,
                customerService
        );


        // Start Application

        mainMenu.showMenu();


    }


}
