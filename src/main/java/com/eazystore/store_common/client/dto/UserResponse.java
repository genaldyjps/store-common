package com.eazystore.store_common.client.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Client-side DTO representing a user as returned by {@code user-service}.
 * Used by {@code UserServiceClient} and any service that calls user-service.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private String userId;
    private String username;
    private String email;
    private UserRole role;
    private AddressDTO address;
}
