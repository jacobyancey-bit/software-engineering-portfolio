package com.twk.restservice.enhanced.service;

import com.twk.restservice.enhanced.model.Customer;
import java.util.List;

public interface EnhancedCRUDService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(String id);
    Customer createCustomer(Customer customer);
    Customer updateCustomer(String id, Customer customer);
    boolean deleteCustomer(String id);
}