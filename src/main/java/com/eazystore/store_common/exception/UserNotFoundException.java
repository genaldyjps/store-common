package com.eazystore.store_common.exception;

/**
 * Thrown when a requested user cannot be found.
 * Maps to HTTP 404 NOT FOUND via {@code CoreExceptionHandler}.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String message) {
        super(message);
    }

    public static UserNotFoundException withId(String id) {
        return new UserNotFoundException("User not found with id: " + id);
    }
}
