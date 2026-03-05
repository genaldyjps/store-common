package com.eazystore.store_common.exception.handler;

import com.eazystore.store_common.exception.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.LocalDateTime;

/**
 * Exception handler for WebFlux {@link WebClientResponseException}.
 *
 * <p>Only registered when {@code spring-webflux} is on the classpath.
 * Activated by {@code ExceptionHandlingAutoConfiguration} when the condition is met.
 *
 * <p>Maps {@link WebClientResponseException} → HTTP 502 BAD GATEWAY.
 */
@Slf4j
@RestControllerAdvice
public class WebClientExceptionHandler {

    @ExceptionHandler(WebClientResponseException.class)
    public ResponseEntity<ErrorResponse> handleWebClientResponseException(
            WebClientResponseException ex, HttpServletRequest request) {
        log.warn("External service error: {} — {}", ex.getStatusCode(), ex.getMessage());
        ErrorResponse body = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_GATEWAY.value())
                .error(HttpStatus.BAD_GATEWAY.getReasonPhrase())
                .message("External service error: " + ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(body);
    }
}
