package com.crimsonlogic.repository;

import com.crimsonlogic.entity.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerRepository {

    private final Map<String, Customer> customerMap = new HashMap<>();

    // Create
    public boolean addCustomer(Customer customer) {

        if (customerMap.containsKey(customer.getCustomerId())) {
            return false;
        }

        customerMap.put(customer.getCustomerId(), customer);
        return true;
    }

    // Read
    public Optional<Customer> getCustomer(String id) {
        return Optional.ofNullable(customerMap.get(id));
    }

    // Update
    public boolean updateCustomer(Customer customer) {

        if (!customerMap.containsKey(customer.getCustomerId())) {
            return false;
        }

        customerMap.put(customer.getCustomerId(), customer);
        return true;
    }

    // Delete
    public boolean deleteCustomer(String customerId) {
        return customerMap.remove(customerId) != null;
    }

    // View All
    public Collection<Customer> getAllCustomers() {
        return customerMap.values();
    }

    public boolean exists(String customerId) {
        return customerMap.containsKey(customerId);
    }

    public int count() {
        return customerMap.size();
    }
}
