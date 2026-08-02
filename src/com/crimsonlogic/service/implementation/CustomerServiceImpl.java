package com.crimsonlogic.service.implementation;

import com.crimsonlogic.entity.Customer;
import com.crimsonlogic.exception.InvalidCustomerIdFormatException;
import com.crimsonlogic.exception.InvalidEmailException;
import com.crimsonlogic.repository.CustomerRepository;
import com.crimsonlogic.service.functionalservices.CustomerService;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.repository = customerRepository;
    }

    // Create
    @Override
    public boolean addCustomer(Customer customer)
            throws InvalidCustomerIdFormatException, InvalidEmailException {

        // Validate Customer ID
        if (customer.getCustomerId() == null ||
                !customer.getCustomerId().matches("C\\d{3}")) {

            throw new InvalidCustomerIdFormatException(
                    "Invalid Customer ID. Format should be C followed by 3 digits.");
        }

        // Validate Email
        if (customer.getEmail() == null ||
                !customer.getEmail()
                        .matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new InvalidEmailException(
                    "Invalid Email Address.");
        }

        // Check duplicate Customer ID
        if (repository.getCustomer(customer.getCustomerId()).isPresent()) {
            System.out.println("Customer ID already exists.");
            return false;
        }

        return repository.addCustomer(customer);
    }


    @Override
    public Optional<Customer> findCustomer(String id) {
        return repository.getCustomer(id);
    }


    @Override
    public boolean updateCustomer(Customer customer) {
        return repository.updateCustomer(customer);
    }


    @Override
    public boolean deleteCustomer(String id) {
        return repository.deleteCustomer(id);
    }


    @Override
    public Collection<Customer> getAllCustomers() {
        return repository.getAllCustomers();
    }


    @Override
    public List<Customer> searchByName(String name) {
        return repository
                .getAllCustomers()
                .stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }


    @Override
    public List<Customer> filterCustomers(Predicate<Customer> predicate) {
        return repository
                .getAllCustomers()
                .stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }


    @Override
    public Optional<Customer> searchCustomer(String name) {
        return repository
                .getAllCustomers()
                .stream()
                .filter(customer ->
                        customer.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}