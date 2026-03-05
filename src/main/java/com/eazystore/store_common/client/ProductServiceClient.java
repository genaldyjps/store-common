package com.eazystore.store_common.client;

import com.eazystore.store_common.client.dto.ProductResponse;
import com.eazystore.store_common.exception.ProductNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

/**
 * HTTP client for {@code product-service}.
 * Registered as a Spring bean by {@code WebClientAutoConfiguration}.
 * The bean is conditional on WebFlux being on the classpath and
 * {@code store.common.web-client.enabled=true} (default).
 */
@Slf4j
public class ProductServiceClient {

    private final WebClient webClient;

    public ProductServiceClient(WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Fetch a single product by its ID.
     *
     * @throws ProductNotFoundException if the product-service returns 404
     */
    public Mono<ProductResponse> getProductById(Long id) {
        log.debug("Fetching product with id: {}", id);
        return webClient.get()
                .uri("/api/v1/products/{id}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response -> {
                    if (response.statusCode().value() == 404) {
                        return Mono.error(ProductNotFoundException.withId(id));
                    }
                    return response.bodyToMono(String.class)
                            .flatMap(body -> Mono.error(new RuntimeException(
                                    "Product service client error: " + body)));
                })
                .onStatus(HttpStatusCode::is5xxServerError, response ->
                        response.bodyToMono(String.class)
                                .flatMap(body -> Mono.error(new RuntimeException(
                                        "Product service server error: " + body))))
                .bodyToMono(ProductResponse.class)
                .timeout(Duration.ofSeconds(5))
                .doOnError(e -> log.warn("Error fetching product {}: {}", id, e.getMessage()));
    }
}
