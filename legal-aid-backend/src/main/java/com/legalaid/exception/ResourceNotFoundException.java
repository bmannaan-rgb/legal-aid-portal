package com.legalaid.exception;

/**
 * Thrown when a requested legal right, legal-aid record, official resource,
 * or FAQ cannot be found by its ID.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
