package com.demo.order_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration  // this is configration for create connection between order and product service
public class WebClientConfig {
    @Bean
    public WebClient.Builder webClientBuilder(){
    	return WebClient.builder();
    }
}
