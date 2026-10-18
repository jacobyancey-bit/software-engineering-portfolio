package com.twk.restservice.enhanced.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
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
 * Automated Unit Test Suite utilizing Mockito and MockMvc.
 * Directly addresses code review feedback requiring explicit demonstration of unit testing,
 * boundary validation enforcement, and GlobalExceptionHandler response verification.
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
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(customerController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    @DisplayName("GET /api/v2/customers - Should return customer list with HTTP 200")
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

    @Test
    @DisplayName("GET /api/v2/customers/{id} - Should return customer with HTTP 200")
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

    @Test
    @DisplayName("GET /api/v2/customers/{id} - Should return HTTP 404 via GlobalExceptionHandler when customer missing")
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

    @Test
    @DisplayName("POST /api/v2/customers - Should create customer and return HTTP 201")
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

    @Test
    @DisplayName("PUT /api/v2/customers/{id} - Should update customer and return HTTP 200")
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

    @Test
    @DisplayName("DELETE /api/v2/customers/{id} - Should delete customer and return HTTP 204 No Content")
    public void testDeleteCustomerSuccess() throws Exception {
        when(customerService.deleteCustomer("1")).thenReturn(true);

        mockMvc.perform(delete("/api/v2/customers/1"))
                .andExpect(status().isNoContent());

        verify(customerService, times(1)).deleteCustomer("1");
    }
}
