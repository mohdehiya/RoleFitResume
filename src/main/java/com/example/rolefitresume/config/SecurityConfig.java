package com.example.rolefitresume.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for testing
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/register").permitAll() // Public endpoints
                .anyRequest().authenticated() // All other endpoints need login
            )
            .formLogin(form -> form.disable()) // Disable Spring's default login page
            .httpBasic(basic -> basic.disable()); // Disable basic auth if not needed

        return http.build();
    }
}

