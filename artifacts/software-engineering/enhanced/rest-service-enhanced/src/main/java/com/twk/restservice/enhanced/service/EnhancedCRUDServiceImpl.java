package com.twk.restservice.enhanced.service;

import com.twk.restservice.enhanced.model.Customer;
import com.twk.restservice.enhanced.exception.DuplicateResourceException;
import com.twk.restservice.enhanced.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Enhanced Service Implementation with thread-safe ConcurrentHashMap storage.
 * Enforces business logic validation including duplicate ID prevention and missing ID handling.
 */
@Service
public class EnhancedCRUDServiceImpl implements EnhancedCRUDService {

    private final Map<String, Customer> customerMap = new ConcurrentHashMap<>();

    public EnhancedCRUDServiceImpl() {
        customerMap.put("1", new Customer("1", "Alice Smith", "alice@example.com"));
        customerMap.put("2", new Customer("2", "Bob Jones", "bob@example.com"));
    }

    @Override
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customerMap.values());
    }

    @Override
    public Customer getCustomerById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID parameter must not be empty.");
        }
        Customer customer = customerMap.get(id);
        if (customer == null) {
            throw new ResourceNotFoundException("Customer not found with ID: " + id);
        }
        return customer;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer object must not be null.");
        }
        if (customer.getId() == null || customer.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID must not be null or blank.");
        }
        if (customerMap.containsKey(customer.getId())) {
            throw new DuplicateResourceException("Customer with ID '" + customer.getId() + "' already exists.");
        }
        customerMap.put(customer.getId(), customer);
        return customer;
    }

    @Override
    public Customer updateCustomer(String id, Customer customer) {
        if (id == null || !customerMap.containsKey(id)) {
            throw new ResourceNotFoundException("Cannot update. Customer not found with ID: " + id);
        }
        customer.setId(id);
        customerMap.put(id, customer);
        return customer;
    }

    @Override
    public boolean deleteCustomer(String id) {
        if (id == null || !customerMap.containsKey(id)) {
            throw new ResourceNotFoundException("Cannot delete. Customer not found with ID: " + id);
        }
        customerMap.remove(id);
        return true;
    }
}