package com.eazystore.store_common.autoconfigure;

import com.eazystore.store_common.exception.handler.CoreExceptionHandler;
import com.eazystore.store_common.exception.handler.WebClientExceptionHandler;
import com.eazystore.store_common.properties.StoreCommonProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Auto-configuration for EazyStore's global exception handling.
 *
 * <p>Registers {@link CoreExceptionHandler} for any servlet-based Spring MVC application.
 * Optionally registers {@link WebClientExceptionHandler} when spring-webflux is on the
 * classpath (for services that call external APIs via {@code WebClient}).
 *
 * <h3>Disable entirely</h3>
 * <pre>store.common.exception-handling.enabled=false</pre>
 *
 * <h3>Disable only the WebClient handler</h3>
 * <pre>store.common.exception-handling.web-client-handler-enabled=false</pre>
 *
 * <h3>Override the handler</h3>
 * <p>Declare your own {@code @RestControllerAdvice} bean of type {@link CoreExceptionHandler}
 * and it will take precedence via {@code @ConditionalOnMissingBean}.
 */
@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass(RestControllerAdvice.class)
@ConditionalOnProperty(
        prefix = "store.common.exception-handling",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true)
@EnableConfigurationProperties(StoreCommonProperties.class)
public class ExceptionHandlingAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(CoreExceptionHandler.class)
    public CoreExceptionHandler coreExceptionHandler() {
        return new CoreExceptionHandler();
    }

    // ── WebClient exception handler (only when spring-webflux is present) ──

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.web.reactive.function.client.WebClientResponseException")
    @ConditionalOnProperty(
            prefix = "store.common.exception-handling",
            name = "web-client-handler-enabled",
            havingValue = "true",
            matchIfMissing = true)
    static class WebClientExceptionConfiguration {

        @Bean
        @ConditionalOnMissingBean(WebClientExceptionHandler.class)
        public WebClientExceptionHandler webClientExceptionHandler() {
            return new WebClientExceptionHandler();
        }
    }
}
