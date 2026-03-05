package com.eazystore.store_common.annotation;

import com.eazystore.store_common.autoconfigure.ExceptionHandlingAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Explicitly enables the store-common global exception handler
 * ({@code CoreExceptionHandler} + optional {@code WebClientExceptionHandler}).
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * @SpringBootApplication
 * @EnableExceptionHandling
 * public class MyServiceApplication { ... }
 * }</pre>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(ExceptionHandlingAutoConfiguration.class)
public @interface EnableExceptionHandling {
}
