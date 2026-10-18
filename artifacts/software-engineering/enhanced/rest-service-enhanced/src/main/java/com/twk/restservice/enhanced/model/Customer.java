package com.twk.restservice.enhanced.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Enhanced Customer Domain Model & DTO with Declarative Validation Annotations.
 * Addresses code review feedback requiring explicit boundary validation.
 */
public class Customer {

    @NotBlank(message = "Customer ID must not be blank")
    @Size(min = 1, max = 10, message = "Customer ID must not exceed 10 characters")
    private String id;

    @NotBlank(message = "Customer name must not be blank")
    @Size(min = 2, max = 50, message = "Customer name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "Customer email must not be blank")
    @Email(message = "Customer email must be a valid email format")
    private String email;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    public Customer() {
        this.createdAt = LocalDateTime.now();
    }

    public Customer(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}