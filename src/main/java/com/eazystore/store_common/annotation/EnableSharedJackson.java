package com.eazystore.store_common.annotation;

import com.eazystore.store_common.autoconfigure.StoreCommonJacksonAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Explicitly enables the store-common shared Jackson {@code ObjectMapper} bean.
 *
 * <h3>Usage</h3>
 * <pre>{@code
 * @SpringBootApplication
 * @EnableSharedJackson
 * public class MyServiceApplication { ... }
 * }</pre>
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(StoreCommonJacksonAutoConfiguration.class)
public @interface EnableSharedJackson {
}
