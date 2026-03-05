package com.eazystore.store_common.exception;

/**
 * Thrown when a requested product cannot be found.
 * Maps to HTTP 404 NOT FOUND via {@code CoreExceptionHandler}.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(String message) {
        super(message);
    }

    public static ProductNotFoundException withId(Long id) {
        return new ProductNotFoundException("Product not found with id: " + id);
    }
}
