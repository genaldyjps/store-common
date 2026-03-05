package com.eazystore.store_common.client.dto;

/**
 * Canonical user role enum matching the {@code user-service} domain model.
 * Services that depend on store-common should use this enum instead of defining their own.
 */
public enum UserRole {
    ADMIN,
    USER,
    GUEST
}
