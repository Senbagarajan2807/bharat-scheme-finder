package com.schemefinder.exception;

/**
 * Thrown when a requested resource (e.g. a scheme by id) doesn't exist.
 * Caught centrally by GlobalExceptionHandler and turned into a 404 response.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
