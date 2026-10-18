package com.twk.restservice.enhanced.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.twk.restservice.enhanced.exception.DuplicateResourceException;
import com.twk.restservice.enhanced.exception.GlobalExceptionHandler;
import com.twk.restservice.enhanced.exception.ResourceNotFoundException;
import com.twk.restservice.enhanced.model.Customer;
import com.twk.restservice.enhanced.service.EnhancedCRUDService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Automated Controller Unit Test Suite utilizing Mockito and MockMvc.
 * Directly addresses instructor 3-1 Journal feedback:
 * "add validation and tests for create, read, update, delete, missing IDs, duplicate IDs, and invalid customer data."
 */
@ExtendWith(MockitoExtension.class)
public class EnhancedCRUDControllerTest {

    private MockMvc mockMvc;

    @Mock
    private EnhancedCRUDService customerService;

    @InjectMocks
    private EnhancedCRUDController customerController;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        objectMapper = new ObjectMapper().findAndRegisterModules();
        mockMvc = MockMvcBuilders.standaloneSetup(customerController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    // 1. READ ALL (HTTP 200)
    @Test
    @DisplayName("Read All: GET /api/v2/customers - Should return customer list with HTTP 200")
    public void testGetAllCustomersSuccess() throws Exception {
        List<Customer> customerList = Arrays.asList(
                new Customer("1", "Alice Smith", "alice@example.com"),
                new Customer("2", "Bob Jones", "bob@example.com")
        );

        when(customerService.getAllCustomers()).thenReturn(customerList);

        mockMvc.perform(get("/api/v2/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Alice Smith")))
                .andExpect(jsonPath("$[1].name", is("Bob Jones")));

        verify(customerService, times(1)).getAllCustomers();
    }

    // 2. READ BY ID (HTTP 200)
    @Test
    @DisplayName("Read by ID: GET /api/v2/customers/{id} - Should return customer with HTTP 200")
    public void testGetCustomerByIdSuccess() throws Exception {
        Customer customer = new Customer("1", "Alice Smith", "alice@example.com");
        when(customerService.getCustomerById("1")).thenReturn(customer);

        mockMvc.perform(get("/api/v2/customers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is("1")))
                .andExpect(jsonPath("$.name", is("Alice Smith")))
                .andExpect(jsonPath("$.email", is("alice@example.com")));

        verify(customerService, times(1)).getCustomerById("1");
    }

    // 3. MISSING ID (HTTP 404 Not Found)
    @Test
    @DisplayName("Missing ID: GET /api/v2/customers/{id} - Should return HTTP 404 via GlobalExceptionHandler")
    public void testGetCustomerNotFound() throws Exception {
        when(customerService.getCustomerById("999"))
                .thenThrow(new ResourceNotFoundException("Customer not found with ID: 999"));

        mockMvc.perform(get("/api/v2/customers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.error", is("Not Found")))
                .andExpect(jsonPath("$.message", containsString("Customer not found with ID: 999")));

        verify(customerService, times(1)).getCustomerById("999");
    }

    // 4. CREATE SUCCESS (HTTP 201 Created)
    @Test
    @DisplayName("Create: POST /api/v2/customers - Should create customer and return HTTP 201")
    public void testCreateCustomerSuccess() throws Exception {
        Customer newCustomer = new Customer("3", "Carol White", "carol@example.com");
        when(customerService.createCustomer(any(Customer.class))).thenReturn(newCustomer);

        mockMvc.perform(post("/api/v2/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newCustomer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is("3")))
                .andExpect(jsonPath("$.name", is("Carol White")))
                .andExpect(jsonPath("$.email", is("carol@example.com")));

        verify(customerService, times(1)).createCustomer(any(Customer.class));
    }

    // 5. DUPLICATE ID (HTTP 409 Conflict)
    @Test
    @DisplayName("Duplicate ID: POST /api/v2/customers - Should return HTTP 409 Conflict when ID already exists")
    public void testCreateCustomerDuplicateId() throws Exception {
        Customer duplicateCustomer = new Customer("1", "Alice Duplicate", "alice.dup@example.com");
        when(customerService.createCustomer(any(Customer.class)))
                .thenThrow(new DuplicateResourceException("Customer with ID '1' already exists."));

        mockMvc.perform(post("/api/v2/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicateCustomer)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status", is(409)))
                .andExpect(jsonPath("$.error", is("Conflict")))
                .andExpect(jsonPath("$.message", containsString("already exists")));

        verify(customerService, times(1)).createCustomer(any(Customer.class));
    }

    // 6. INVALID CUSTOMER DATA - Malformed Email (HTTP 400 Bad Request)
    @Test
    @DisplayName("Invalid Data: POST /api/v2/customers - Should return HTTP 400 Bad Request for invalid email")
    public void testCreateCustomerInvalidEmail() throws Exception {
        Customer invalidCustomer = new Customer("4", "David Clark", "not-a-valid-email");

        mockMvc.perform(post("/api/v2/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCustomer)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.error", is("Validation Failed")))
                .andExpect(jsonPath("$.fieldErrors.email", containsString("valid email format")));

        verify(customerService, never()).createCustomer(any(Customer.class));
    }

    // 7. INVALID CUSTOMER DATA - Blank Name (HTTP 400 Bad Request)
    @Test
    @DisplayName("Invalid Data: POST /api/v2/customers - Should return HTTP 400 Bad Request for blank name")
    public void testCreateCustomerBlankName() throws Exception {
        Customer blankNameCustomer = new Customer("5", "", "valid@example.com");

        mockMvc.perform(post("/api/v2/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(blankNameCustomer)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.fieldErrors.name", notNullValue()));

        verify(customerService, never()).createCustomer(any(Customer.class));
    }

    // 12. INVALID CUSTOMER DATA - Blank ID (HTTP 400 Bad Request)
    @Test
    @DisplayName("Invalid Data: POST /api/v2/customers - Should return HTTP 400 Bad Request for blank id")
    public void testCreateCustomerBlankId() throws Exception {
        // Pass a blank string for id — @NotBlank on Customer.id should trigger HTTP 400
        Customer blankIdCustomer = new Customer("", "Eve Adams", "eve@example.com");

        mockMvc.perform(post("/api/v2/customers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(blankIdCustomer)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.fieldErrors.id", notNullValue()));

        verify(customerService, never()).createCustomer(any(Customer.class));
    }

    // 8. UPDATE SUCCESS (HTTP 200 OK)
    @Test
    @DisplayName("Update: PUT /api/v2/customers/{id} - Should update customer and return HTTP 200")
    public void testUpdateCustomerSuccess() throws Exception {
        Customer updatedInfo = new Customer("1", "Alice Updated", "alice.updated@example.com");
        when(customerService.updateCustomer(eq("1"), any(Customer.class))).thenReturn(updatedInfo);

        mockMvc.perform(put("/api/v2/customers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedInfo)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Alice Updated")));

        verify(customerService, times(1)).updateCustomer(eq("1"), any(Customer.class));
    }

    // 9. UPDATE MISSING ID (HTTP 404 Not Found)
    @Test
    @DisplayName("Missing ID on Update: PUT /api/v2/customers/{id} - Should return HTTP 404 Not Found")
    public void testUpdateCustomerNotFound() throws Exception {
        Customer updateInfo = new Customer("999", "Ghost", "ghost@example.com");
        when(customerService.updateCustomer(eq("999"), any(Customer.class)))
                .thenThrow(new ResourceNotFoundException("Cannot update. Customer not found with ID: 999"));

        mockMvc.perform(put("/api/v2/customers/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateInfo)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("Cannot update")));

        verify(customerService, times(1)).updateCustomer(eq("999"), any(Customer.class));
    }

    // 10. DELETE SUCCESS (HTTP 204 No Content)
    @Test
    @DisplayName("Delete: DELETE /api/v2/customers/{id} - Should delete customer and return HTTP 204 No Content")
    public void testDeleteCustomerSuccess() throws Exception {
        when(customerService.deleteCustomer("1")).thenReturn(true);

        mockMvc.perform(delete("/api/v2/customers/1"))
                .andExpect(status().isNoContent());

        verify(customerService, times(1)).deleteCustomer("1");
    }

    // 11. DELETE MISSING ID (HTTP 404 Not Found)
    @Test
    @DisplayName("Missing ID on Delete: DELETE /api/v2/customers/{id} - Should return HTTP 404 Not Found")
    public void testDeleteCustomerNotFound() throws Exception {
        when(customerService.deleteCustomer("999"))
                .thenThrow(new ResourceNotFoundException("Cannot delete. Customer not found with ID: 999"));

        mockMvc.perform(delete("/api/v2/customers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("Cannot delete")));

        verify(customerService, times(1)).deleteCustomer("999");
    }
}
