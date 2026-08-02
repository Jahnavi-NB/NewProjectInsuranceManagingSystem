package com.crimsonlogic.service.functionalservices;

import com.crimsonlogic.entity.Customer;
import com.crimsonlogic.exception.InvalidCustomerIdFormatException;
import com.crimsonlogic.exception.InvalidEmailException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public interface CustomerService {

    // Create Customer
    boolean addCustomer(Customer customer)
            throws InvalidCustomerIdFormatException, InvalidEmailException;

    // Find Customer By ID
    Optional<Customer> findCustomer(String id);

    // Update Customer
    boolean updateCustomer(Customer customer);

    // Delete Customer
    boolean deleteCustomer(String id);

    // Get All Customers
    Collection<Customer> getAllCustomers();

    // Search Customer By Name
    List<Customer> searchByName(String name);

    // Functional Interface (Predicate)
    List<Customer> filterCustomers(Predicate<Customer> predicate);
    // Search Customer
    Optional<Customer> searchCustomer(String name);

}