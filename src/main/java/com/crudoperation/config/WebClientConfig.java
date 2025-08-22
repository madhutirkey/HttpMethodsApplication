package com.crudoperation.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WebClientConfig {
	@Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
