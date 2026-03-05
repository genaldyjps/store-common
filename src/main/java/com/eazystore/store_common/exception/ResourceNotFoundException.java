package com.eazystore.store_common.exception;

/**
 * Thrown when a requested generic resource cannot be found.
 * Maps to HTTP 404 NOT FOUND via {@code CoreExceptionHandler}.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
