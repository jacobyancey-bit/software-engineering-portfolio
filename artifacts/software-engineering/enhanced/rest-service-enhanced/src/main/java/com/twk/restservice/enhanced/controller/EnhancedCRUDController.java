package com.twk.restservice.enhanced.controller;

import com.twk.restservice.enhanced.model.Customer;
import com.twk.restservice.enhanced.service.EnhancedCRUDService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * Enhanced RESTful Controller implementing Model-View-Controller (MVC) architecture.
 * Addresses code review feedback by enforcing explicit @Valid boundary validation on incoming payloads.
 */
@RestController
@RequestMapping("/api/v2/customers")
@Validated
public class EnhancedCRUDController {

    private final EnhancedCRUDService customerService;

    // Inversion of Control (IoC) Constructor Injection
    public EnhancedCRUDController(EnhancedCRUDService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable @Size(max = 10, message = "ID must not exceed 10 characters") String id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@Valid @RequestBody Customer customer) {
        Customer created = customerService.createCustomer(customer);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable @Size(max = 10, message = "ID must not exceed 10 characters") String id,
            @Valid @RequestBody Customer customer) {
        Customer updated = customerService.updateCustomer(id, customer);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable @Size(max = 10, message = "ID must not exceed 10 characters") String id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}