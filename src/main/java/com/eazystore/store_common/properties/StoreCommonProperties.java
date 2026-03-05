package com.eazystore.store_common.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

/**
 * Centralised configuration properties for {@code store-common}.
 *
 * <pre>
 * store:
 *   common:
 *     exception-handling:
 *       enabled: true                   # default
 *       web-client-handler-enabled: true # default
 *     jackson:
 *       enabled: true                   # default
 *       date-time-format: "yyyy-MM-dd'T'HH:mm:ss"
 *     web-client:
 *       enabled: true                   # default
 *       connect-timeout-ms: 5000
 *       read-timeout-ms: 5000
 *       product-service:
 *         base-url: http://localhost:8082
 *       user-service:
 *         base-url: http://localhost:8081
 * </pre>
 */
@Data
@ConfigurationProperties(prefix = "store.common")
public class StoreCommonProperties {

    @NestedConfigurationProperty
    private ExceptionHandling exceptionHandling = new ExceptionHandling();

    @NestedConfigurationProperty
    private Jackson jackson = new Jackson();

    @NestedConfigurationProperty
    private WebClientSettings webClient = new WebClientSettings();

    // ─── Nested types ────────────────────────────────────────────────────────

    @Data
    public static class ExceptionHandling {
        /** Enable/disable the auto-configured {@code CoreExceptionHandler}. */
        private boolean enabled = true;
        /**
         * Enable/disable the {@code WebClientExceptionHandler} (requires spring-webflux
         * on the classpath in addition to this property being {@code true}).
         */
        private boolean webClientHandlerEnabled = true;
    }

    @Data
    public static class Jackson {
        /** Enable/disable the auto-configured {@code ObjectMapper} bean. */
        private boolean enabled = true;
        /** Format string for {@code LocalDateTime} serialisation. */
        private String dateTimeFormat = "yyyy-MM-dd'T'HH:mm:ss";
    }

    @Data
    public static class WebClientSettings {
        /** Enable/disable WebClient bean and HTTP-client auto-configuration. */
        private boolean enabled = true;
        /** TCP connection timeout in milliseconds. */
        private int connectTimeoutMs = 5000;
        /** Response read timeout in milliseconds. */
        private int readTimeoutMs = 5000;

        @NestedConfigurationProperty
        private ServiceConfig productService = new ServiceConfig();

        @NestedConfigurationProperty
        private ServiceConfig userService = new ServiceConfig();

        @Data
        public static class ServiceConfig {
            /** Base URL of the downstream service (e.g. {@code http://localhost:8082}). */
            private String baseUrl;
        }
    }
}
