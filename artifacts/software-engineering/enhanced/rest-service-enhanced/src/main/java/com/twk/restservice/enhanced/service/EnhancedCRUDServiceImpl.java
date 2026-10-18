package com.twk.restservice.enhanced.service;

import com.twk.restservice.enhanced.model.Customer;
import com.twk.restservice.enhanced.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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
        Customer customer = customerMap.get(id);
        if (customer == null) {
            throw new ResourceNotFoundException("Customer not found with ID: " + id);
        }
        return customer;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        customerMap.put(customer.getId(), customer);
        return customer;
    }

    @Override
    public Customer updateCustomer(String id, Customer customer) {
        if (!customerMap.containsKey(id)) {
            throw new ResourceNotFoundException("Cannot update. Customer not found with ID: " + id);
        }
        customer.setId(id);
        customerMap.put(id, customer);
        return customer;
    }

    @Override
    public boolean deleteCustomer(String id) {
        if (!customerMap.containsKey(id)) {
            throw new ResourceNotFoundException("Cannot delete. Customer not found with ID: " + id);
        }
        customerMap.remove(id);
        return true;
    }
}