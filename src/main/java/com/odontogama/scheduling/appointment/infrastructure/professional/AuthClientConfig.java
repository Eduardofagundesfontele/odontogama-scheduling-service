package com.odontogama.scheduling.appointment.infrastructure.professional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AuthClientConfig {

    @Bean
    public RestClient authRestClient(@Value("${auth.service.url}") String authUrl) {
        return RestClient.builder()
                .baseUrl(authUrl)
                .build();
    }
}
