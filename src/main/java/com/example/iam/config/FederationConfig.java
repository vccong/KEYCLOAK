package com.example.iam.config;

import com.example.iam.federation.UserFederationProvider;
import com.example.iam.federation.UserFederationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Inject tất cả provider federation vào UserFederationService
 */
@Configuration
public class FederationConfig {

    @Bean
    public UserFederationService userFederationService(List<UserFederationProvider> providers) {
        return new UserFederationService(providers);
    }
}
