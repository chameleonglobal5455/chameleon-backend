package com.chameleonglobal.chameleonsetgateway.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

import java.util.List;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Value("${spring.security.public-paths}")
    private String[] publicPaths;

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity serverHttpSecurity) {
        // DISABLED FOR LOCAL DEVELOPMENT - Allow all requests without authentication
        serverHttpSecurity
                .authorizeExchange(exchange -> exchange
                        .anyExchange().permitAll()) // Permit all requests
                .csrf().disable(); // Disable CSRF protection

        return serverHttpSecurity.build();
    }
}
