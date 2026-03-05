package com.eazystore.store_common.exception;

/**
 * Thrown when attempting to register or update a user with an email address that
 * already belongs to another account.
 * Maps to HTTP 409 CONFLICT via {@code CoreExceptionHandler}.
 */
public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String message) {
        super(message);
    }

    public static DuplicateEmailException withEmail(String email) {
        return new DuplicateEmailException("A user with email '" + email + "' already exists");
    }
}
