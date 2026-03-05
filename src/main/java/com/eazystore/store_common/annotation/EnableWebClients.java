package com.eazystore.store_common.annotation;

import com.eazystore.store_common.autoconfigure.WebClientAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Explicitly enables {@code WebClient} beans and HTTP service clients
 * ({@code ProductServiceClient}, {@code UserServiceClient}).
 *
 * <p>Requires {@code spring-boot-starter-webflux} on the classpath.
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * @SpringBootApplication
 * @EnableWebClients
 * public class MyServiceApplication { ... }
 * }</pre>
 *
 * <h3>Required properties</h3>
 * <pre>
 * store.common.web-client.product-service.base-url=http://product-service:8082
 * store.common.web-client.user-service.base-url=http://user-service:8081
 * </pre>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(WebClientAutoConfiguration.class)
public @interface EnableWebClients {
}
