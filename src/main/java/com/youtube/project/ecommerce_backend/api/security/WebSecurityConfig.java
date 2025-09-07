package com.youtube.project.ecommerce_backend.api.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.RequestMatcherProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFilter;

@Configuration
public class WebSecurityConfig {
    @Autowired
    private JWTRequestFilter jwtRequestFilter;


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, RequestMatcherProvider requestMatcherProvider) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable).cors(
                AbstractHttpConfigurer::disable);

        http.addFilterBefore(jwtRequestFilter, AuthenticationFilter.class);
        http.authorizeHttpRequests(

                auth ->
                        auth.requestMatchers("/product",
                                        "/auth/register",
                                        "/auth/login",
                                        "/auth/forgot",
                                        "/auth/reset",
                                        "/auth/verify")
                                .permitAll()
                                .anyRequest()
                                .authenticated());
        return http.build();

    }
}
