package com.eazystore.store_common.autoconfigure;

import com.eazystore.store_common.config.JacksonConfig;
import com.eazystore.store_common.properties.StoreCommonProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.jackson.JacksonAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

/**
 * Auto-configuration for the shared Jackson {@link ObjectMapper}.
 *
 * <p>Runs <em>before</em> Spring Boot's own {@link JacksonAutoConfiguration} so that
 * store-common's customised {@code ObjectMapper} is the only one registered.
 * Spring Boot's auto-configuration will skip its own bean because of
 * {@code @ConditionalOnMissingBean(ObjectMapper.class)}.
 *
 * <h3>Disable</h3>
 * <pre>store.common.jackson.enabled=false</pre>
 *
 * <h3>Override the date-time format</h3>
 * <pre>store.common.jackson.date-time-format=yyyy-MM-dd'T'HH:mm:ss.SSS</pre>
 *
 * <h3>Supply your own ObjectMapper</h3>
 * <p>Declare an {@code ObjectMapper} bean in your service config — this bean will not
 * be registered (guarded by {@code @ConditionalOnMissingBean}).
 */
@AutoConfiguration(before = JacksonAutoConfiguration.class)
@ConditionalOnClass(ObjectMapper.class)
@ConditionalOnProperty(
        prefix = "store.common.jackson",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true)
@EnableConfigurationProperties(StoreCommonProperties.class)
public class StoreCommonJacksonAutoConfiguration {

    @Bean
    @Primary
    @ConditionalOnMissingBean(ObjectMapper.class)
    public ObjectMapper storeCommonObjectMapper(StoreCommonProperties properties) {
        return new JacksonConfig(properties.getJackson().getDateTimeFormat()).objectMapper();
    }
}
