package com.eazystore.store_common.exception;

/**
 * Thrown when a requested operation cannot be completed because the available product
 * stock is insufficient.
 * Maps to HTTP 409 CONFLICT via {@code CoreExceptionHandler}.
 */
public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(String message) {
        super(message);
    }

    public static InsufficientStockException forProduct(Long productId) {
        return new InsufficientStockException(
                "Insufficient stock for product with id: " + productId);
    }
}
