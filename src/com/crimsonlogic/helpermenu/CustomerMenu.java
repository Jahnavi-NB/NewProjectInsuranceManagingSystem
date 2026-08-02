package com.crimsonlogic.helpermenu;

import com.crimsonlogic.entity.Customer;
import com.crimsonlogic.exception.InvalidCustomerIdFormatException;
import com.crimsonlogic.exception.InvalidEmailException;
import com.crimsonlogic.service.functionalservices.CustomerService;

import java.time.LocalDate;
import java.util.Scanner;

public class CustomerMenu {

    private final CustomerService service;
    private final Scanner sc;

    public CustomerMenu(CustomerService service) {
        this.service = service;
        this.sc = new Scanner(System.in);
    }

    public void showMenu() {

        int choice;

        do {

            System.out.println();
            System.out.println("========== CUSTOMER MENU ==========");
            System.out.println("1. Register Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerCustomer();
                    break;

                case 2:
                    viewCustomers();
                    break;

                case 3:
                    searchCustomer();
                    break;

                case 4:
                    deleteCustomer();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);
    }


    // Register the customer details
    private void registerCustomer() {

        sc.nextLine();

        System.out.print("Customer ID : ");
        String id = sc.nextLine();

        System.out.print("Name : ");
        String name = sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.print("Mobile : ");
        String mobile = sc.nextLine();

        System.out.print("Address : ");
        String address = sc.nextLine();

        System.out.print("City : ");
        String city = sc.nextLine();


        Customer customer = new Customer(
                id,
                name,
                email,
                mobile,
                address,
                id,
                LocalDate.now(),
                city
        );


        try {

            boolean status = service.addCustomer(customer);

            if (status) {
                System.out.println("\n Customer Registered Successfully.");
            } else {
                System.out.println("\n Customer Already Exists.");
            }

        } catch (InvalidCustomerIdFormatException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (InvalidEmailException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }


    // View the customers
    private void viewCustomers() {

        if (service.getAllCustomers().isEmpty()) {

            System.out.println("No Customers Found.");

        } else {

            System.out.println("\n========== CUSTOMER LIST ==========");

            service.getAllCustomers()
                    .forEach(System.out::println);
        }
    }


    // Search customer
    private void searchCustomer() {

        sc.nextLine();

        System.out.print("Enter Customer Name : ");
        String name = sc.nextLine();

        if (service.searchByName(name).isEmpty()) {

            System.out.println("Customer Not Found.");

        } else {

            System.out.println("\n========== CUSTOMER DETAILS ==========");

            service.searchByName(name)
                    .forEach(System.out::println);
        }
    }


    // Delete customer
    private void deleteCustomer() {

        System.out.print("Enter Customer ID : ");
        String id = sc.nextLine();

        if (service.deleteCustomer(id)) {

            System.out.println("Customer Deleted Successfully.");

        } else {

            System.out.println("Customer Not Found.");
        }
    }
}