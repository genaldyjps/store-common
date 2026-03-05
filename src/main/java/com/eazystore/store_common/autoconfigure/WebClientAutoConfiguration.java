package com.eazystore.store_common.autoconfigure;

import com.eazystore.store_common.client.ProductServiceClient;
import com.eazystore.store_common.client.UserServiceClient;
import com.eazystore.store_common.properties.StoreCommonProperties;
import io.netty.channel.ChannelOption;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

/**
 * Auto-configuration for WebClient beans and HTTP service clients.
 *
 * <p>Only activated when {@code spring-boot-starter-webflux} is on the classpath.
 * Creates:
 * <ul>
 *   <li>Named {@code WebClient} beans: {@code "productServiceWebClient"}, {@code "userServiceWebClient"}</li>
 *   <li>{@link ProductServiceClient} and {@link UserServiceClient} beans</li>
 * </ul>
 *
 * <h3>Required properties</h3>
 * <pre>
 * store.common.web-client.product-service.base-url=http://localhost:8082
 * store.common.web-client.user-service.base-url=http://localhost:8081
 * </pre>
 *
 * <h3>Disable entirely</h3>
 * <pre>store.common.web-client.enabled=false</pre>
 *
 * <h3>Override a WebClient bean</h3>
 * <p>Declare your own bean named {@code "productServiceWebClient"} or
 * {@code "userServiceWebClient"} and this auto-configuration will skip creating it.
 */
@AutoConfiguration
@ConditionalOnClass(WebClient.class)
@ConditionalOnProperty(
        prefix = "store.common.web-client",
        name = "enabled",
        havingValue = "true",
        matchIfMissing = true)
@EnableConfigurationProperties(StoreCommonProperties.class)
public class WebClientAutoConfiguration {

    @Bean("productServiceWebClient")
    @ConditionalOnMissingBean(name = "productServiceWebClient")
    public WebClient productServiceWebClient(
            WebClient.Builder builder,
            StoreCommonProperties properties) {
        StoreCommonProperties.WebClientSettings wc = properties.getWebClient();
        return builder
                .baseUrl(wc.getProductService().getBaseUrl())
                .clientConnector(new ReactorClientHttpConnector(buildHttpClient(wc)))
                .build();
    }

    @Bean("userServiceWebClient")
    @ConditionalOnMissingBean(name = "userServiceWebClient")
    public WebClient userServiceWebClient(
            WebClient.Builder builder,
            StoreCommonProperties properties) {
        StoreCommonProperties.WebClientSettings wc = properties.getWebClient();
        return builder
                .baseUrl(wc.getUserService().getBaseUrl())
                .clientConnector(new ReactorClientHttpConnector(buildHttpClient(wc)))
                .build();
    }

    @Bean
    @ConditionalOnMissingBean(ProductServiceClient.class)
    public ProductServiceClient productServiceClient(
            @Qualifier("productServiceWebClient") WebClient webClient) {
        return new ProductServiceClient(webClient);
    }

    @Bean
    @ConditionalOnMissingBean(UserServiceClient.class)
    public UserServiceClient userServiceClient(
            @Qualifier("userServiceWebClient") WebClient webClient) {
        return new UserServiceClient(webClient);
    }

    // ─── helpers ─────────────────────────────────────────────────────────────

    private HttpClient buildHttpClient(StoreCommonProperties.WebClientSettings wc) {
        return HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, wc.getConnectTimeoutMs())
                .responseTimeout(Duration.ofMillis(wc.getReadTimeoutMs()));
    }
}
