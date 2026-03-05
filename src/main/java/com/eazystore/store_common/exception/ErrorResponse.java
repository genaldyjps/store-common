package com.eazystore.store_common.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Unified error response DTO returned by all EazyStore services for API errors.
 *
 * <ul>
 *   <li>{@code validationErrors} is only populated for 400 validation failures and is
 *       omitted from JSON when null ({@code @JsonInclude(NON_NULL)}).</li>
 * </ul>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    /** Field-level validation errors — populated only for 400 BAD_REQUEST responses. */
    private Map<String, String> validationErrors;
}
