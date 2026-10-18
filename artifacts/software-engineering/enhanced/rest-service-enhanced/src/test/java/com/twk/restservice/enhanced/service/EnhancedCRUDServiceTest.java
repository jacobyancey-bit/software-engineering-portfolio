package com.twk.restservice.enhanced.service;

import com.twk.restservice.enhanced.exception.DuplicateResourceException;
import com.twk.restservice.enhanced.exception.ResourceNotFoundException;
import com.twk.restservice.enhanced.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test Suite for EnhancedCRUDServiceImpl.
 * Directly addresses instructor 3-1 Journal feedback:
 * "add validation and tests for create, read, update, delete, missing IDs, duplicate IDs, and invalid customer data."
 */
public class EnhancedCRUDServiceTest {

    private EnhancedCRUDServiceImpl service;

    @BeforeEach
    public void setup() {
        service = new EnhancedCRUDServiceImpl();
    }

    // 1. READ TESTS
    @Test
    @DisplayName("Read: Should retrieve all initial customers")
    public void testGetAllCustomers() {
        List<Customer> customers = service.getAllCustomers();
        assertNotNull(customers);
        assertEquals(2, customers.size());
    }

    @Test
    @DisplayName("Read: Should retrieve single customer by existing ID")
    public void testGetCustomerByIdSuccess() {
        Customer customer = service.getCustomerById("1");
        assertNotNull(customer);
        assertEquals("1", customer.getId());
        assertEquals("Alice Smith", customer.getName());
    }

    // 2. MISSING ID TEST (Read)
    @Test
    @DisplayName("Missing ID: Should throw ResourceNotFoundException when querying non-existent ID")
    public void testGetCustomerByIdMissingIdThrowsException() {
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            service.getCustomerById("999");
        });
        assertTrue(ex.getMessage().contains("Customer not found with ID: 999"));
    }

    // 3. CREATE TEST
    @Test
    @DisplayName("Create: Should create new customer with unique ID")
    public void testCreateCustomerSuccess() {
        Customer newCustomer = new Customer("3", "Charlie Brown", "charlie@example.com");
        Customer created = service.createCustomer(newCustomer);

        assertNotNull(created);
        assertEquals("3", created.getId());
        assertEquals(3, service.getAllCustomers().size());
    }

    // 4. DUPLICATE ID TEST (Create)
    @Test
    @DisplayName("Duplicate ID: Should throw DuplicateResourceException when creating existing ID")
    public void testCreateCustomerDuplicateIdThrowsException() {
        Customer duplicate = new Customer("1", "Duplicate Alice", "duplicate@example.com");
        DuplicateResourceException ex = assertThrows(DuplicateResourceException.class, () -> {
            service.createCustomer(duplicate);
        });
        assertTrue(ex.getMessage().contains("Customer with ID '1' already exists"));
    }

    // 5. NULL / BLANK ID TEST (Create)
    @Test
    @DisplayName("Null ID: Should throw IllegalArgumentException when creating customer with blank ID")
    public void testCreateCustomerNullIdThrowsException() {
        Customer nullIdCustomer = new Customer(null, "Frank Null", "frank@example.com");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.createCustomer(nullIdCustomer);
        });
        assertTrue(ex.getMessage().contains("Customer ID must not be null or blank"));
    }

    // 5. UPDATE TEST
    @Test
    @DisplayName("Update: Should update existing customer details")
    public void testUpdateCustomerSuccess() {
        Customer updatedData = new Customer("1", "Alice Johnson", "alice.johnson@example.com");
        Customer result = service.updateCustomer("1", updatedData);

        assertNotNull(result);
        assertEquals("Alice Johnson", result.getName());
        assertEquals("alice.johnson@example.com", result.getEmail());
    }

    // 6. MISSING ID TEST (Update)
    @Test
    @DisplayName("Missing ID: Should throw ResourceNotFoundException when updating non-existent ID")
    public void testUpdateCustomerMissingIdThrowsException() {
        Customer missingData = new Customer("999", "Ghost", "ghost@example.com");
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            service.updateCustomer("999", missingData);
        });
        assertTrue(ex.getMessage().contains("Cannot update. Customer not found with ID: 999"));
    }

    // 7. DELETE TEST
    @Test
    @DisplayName("Delete: Should remove existing customer")
    public void testDeleteCustomerSuccess() {
        boolean deleted = service.deleteCustomer("2");
        assertTrue(deleted);
        assertEquals(1, service.getAllCustomers().size());
        assertThrows(ResourceNotFoundException.class, () -> service.getCustomerById("2"));
    }

    // 8. MISSING ID TEST (Delete)
    @Test
    @DisplayName("Missing ID: Should throw ResourceNotFoundException when deleting non-existent ID")
    public void testDeleteCustomerMissingIdThrowsException() {
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> {
            service.deleteCustomer("999");
        });
        assertTrue(ex.getMessage().contains("Cannot delete. Customer not found with ID: 999"));
    }
}
