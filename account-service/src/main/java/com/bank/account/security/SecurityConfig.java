package com.bank.account.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    /** Only calls that change money need the service token. */
    @Bean
    SecurityFilterChain moneyChain(HttpSecurity http, @Value("${security.service-token}") String token)
            throws Exception {
        return http.securityMatcher("/api/v1/accounts/*/debit", "/api/v1/accounts/*/credit")
                .csrf(AbstractHttpConfigurer::disable)
                .addFilterBefore(new ServiceTokenFilter(token), UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .build();
    }

    @Bean
    SecurityFilterChain readChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth ->
                        auth.requestMatchers(HttpMethod.GET, "/**").permitAll().anyRequest().denyAll())
                .build();
    }
}
