package com.crimsonlogic.entity;

import com.crimsonlogic.entity.abstracts.Person;
import com.crimsonlogic.entity.abstracts.Policy;
import com.crimsonlogic.exception.InvalidCustomerIdFormatException;
import com.crimsonlogic.exception.InvalidEmailException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Customer extends Person {
    private String customerId;
    private LocalDate dateOfBirth;
    private String city;
    private List<String> policyNumbers;
    private final List<Policy> policies = new ArrayList<>();

    // Default Constructor
    public Customer() {
        policyNumbers = new ArrayList<>();

    }

    // Parameterized Constructor
    public Customer(
            String personId,
            String name,
            String email,
            String mobile,
            String address,
            String customerId,
            LocalDate dateOfBirth,
            String city) {

        super(
                personId,
                name,
                email,
                mobile,
                address
        );

        this.customerId = customerId;
        this.dateOfBirth = dateOfBirth;
        this.city = city;
        this.policyNumbers = new ArrayList<>();

    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;

    }
    public void setCustomerId(String customerId) {
        this.customerId = customerId;

    }
    public LocalDate getDateOfBirth() {
        return dateOfBirth;

    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;

    }

    public String getCity() {
        return city;

    }

    public void setCity(String city) {
        this.city = city;

    }

    public List<String> getPolicyNumbers() {
        return policyNumbers;

    }

    public void setPolicyNumbers(List<String> policyNumbers) {
        this.policyNumbers = policyNumbers;

    }

    // Add Policy Number
    public void addPolicy(String policyNumber) {
        policyNumbers.add(policyNumber);

    }

    // Remove Policy Number
    public void removePolicy(String policyNumber) {
        policyNumbers.remove(policyNumber);

    }

    // Add Policy Object
    public void addPolicy(Policy policy) {
        policies.add(policy);

    }

    public List<Policy> getPolicies() {
        return policies;

    }


    // USER DEFINED EXCEPTION 1
    // Customer ID Validation
    public void validateCustomerId() throws InvalidCustomerIdFormatException {

        if (customerId == null ||
                !customerId.matches("C\\d{3}")) {

            throw new InvalidCustomerIdFormatException(
                    "Customer ID must start with C followed by 3 digits"
            );
        }
    }

    // USER DEFINED EXCEPTION 2
    // Email Validation

    public void validateEmail() throws InvalidEmailException {
        if(getEmail() == null || !getEmail().contains("@")) {

            throw new InvalidEmailException(
                    "Invalid Email Format"
            );
        }
    }

    @Override
    public void displayDetails() {

        System.out.println("----------- Customer Details -----------");


        System.out.println("Person ID      : " + getPersonId());
        System.out.println("Customer ID    : " + customerId);
        System.out.println("Name        : " + getName());
        System.out.println("Email          : " + getEmail());
        System.out.println("Mobile         : " + getMobile());
        System.out.println("Address        : " + getAddress());
        System.out.println("City           : " + city);
        System.out.println("Date of Birth  : " + dateOfBirth);
        System.out.println("Policies       : " + policyNumbers);

    }

    @Override
    public String toString() {

        return "Customer{" +
                "customerId=" + customerId +
                ", name='" + getName() + '\'' +
                ", city='" + city + '\'' +
                ", email='" + getEmail() + '\'' +
                ", mobile='" + getMobile() + '\'' +
                ", policies=" + policyNumbers +
                '}';

    }


    @Override
    public boolean equals(Object obj) {
        if(this == obj)
            return true;

        if(!(obj instanceof Customer))
            return false;

        Customer customer = (Customer)obj;

        return customerId == customer.customerId;


    }
    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

}