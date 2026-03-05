package com.eazystore.store_common.annotation;

import com.eazystore.store_common.autoconfigure.ExceptionHandlingAutoConfiguration;
import com.eazystore.store_common.autoconfigure.StoreCommonJacksonAutoConfiguration;
import com.eazystore.store_common.autoconfigure.WebClientAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Explicitly enables <em>all</em> store-common features on the annotated
 * {@code @SpringBootApplication} class.
 *
 * <p>This is an alternative to relying on Spring Boot's auto-configuration.
 * Useful when auto-configuration is excluded or when an explicit opt-in is preferred.
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * @SpringBootApplication
 * @EnableStoreCommon
 * public class MyServiceApplication { ... }
 * }</pre>
 *
 * <p>Individual features can be enabled via the more fine-grained annotations:
 * {@link EnableExceptionHandling}, {@link EnableSharedJackson}, {@link EnableWebClients}.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import({
        ExceptionHandlingAutoConfiguration.class,
        StoreCommonJacksonAutoConfiguration.class,
        WebClientAutoConfiguration.class
})
public @interface EnableStoreCommon {
}
