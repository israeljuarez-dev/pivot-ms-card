package com.proyecto_final.ms_card.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancedWebClientBuilder() {
        return WebClient.builder();
    }

    @Bean
    public WebClient accountWebClient(
            final WebClient.Builder loadBalancedWebClientBuilder,
            @Value("${account-service.base-url}") final String baseUrl) {
        return loadBalancedWebClientBuilder.baseUrl(baseUrl).build();
    }
}
