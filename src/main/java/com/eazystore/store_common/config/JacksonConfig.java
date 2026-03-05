package com.eazystore.store_common.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Factory for creating the shared {@link ObjectMapper} bean.
 * <p>Not a {@code @Configuration} class — instantiated and registered as a bean by
 * {@code StoreCommonJacksonAutoConfiguration} so that consumers can supply their own
 * {@code ObjectMapper} bean to override it via {@code @ConditionalOnMissingBean}.
 */
public class JacksonConfig {

    private final String dateTimeFormat;

    public JacksonConfig(String dateTimeFormat) {
        this.dateTimeFormat = dateTimeFormat;
    }

    /**
     * Creates an {@link ObjectMapper} that serialises {@link LocalDateTime} as
     * {@code "yyyy-MM-dd'T'HH:mm:ss"} (or a custom format from {@code store.common.jackson.date-time-format}).
     */
    public ObjectMapper objectMapper() {
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addSerializer(LocalDateTime.class,
                new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(dateTimeFormat)));

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(javaTimeModule);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
}
