package com.eazystore.store_common.client;

import com.eazystore.store_common.client.dto.UserResponse;
import com.eazystore.store_common.exception.UserNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * HTTP client for {@code user-service}.
 * Registered as a Spring bean by {@code WebClientAutoConfiguration}.
 * The bean is conditional on WebFlux being on the classpath and
 * {@code store.common.web-client.enabled=true} (default).
 */
@Slf4j
public class UserServiceClient {

    private final WebClient webClient;

    public UserServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Fetch a single user by their ID.
     *
     * @throws UserNotFoundException if the user-service returns 404
     */
    public Mono<UserResponse> getUserById(String id) {
        log.debug("Fetching user with id: {}", id);
        return webClient.get()
                .uri("/api/users/{id}", id)   // user-service mapping is /api/users (no /v1)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> {
                    if (response.statusCode().value() == 404) {
                        return Mono.error(UserNotFoundException.withId(id));
                    }
                    return response.bodyToMono(String.class)
                            .flatMap(body -> Mono.error(new RuntimeException(
                                    "User service client error: " + body)));
                })
                .onStatus(HttpStatusCode::is5xxServerError, response ->
                        response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new RuntimeException(
                                        "User service server error: " + body))))
                .bodyToMono(UserResponse.class)
                .timeout(Duration.ofSeconds(5))
                .doOnError(e -> log.warn("Error fetching user {}: {}", id, e.getMessage()));
    }
}
