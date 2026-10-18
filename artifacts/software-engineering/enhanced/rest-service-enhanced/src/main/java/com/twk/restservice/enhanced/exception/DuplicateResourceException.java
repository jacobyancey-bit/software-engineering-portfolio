package com.twk.restservice.enhanced.exception;

/**
 * Custom domain exception thrown when attempting to create a resource with an ID that already exists.
 * Mapped to HTTP 409 Conflict in GlobalExceptionHandler.
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
