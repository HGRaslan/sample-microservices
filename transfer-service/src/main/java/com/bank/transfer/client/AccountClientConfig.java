package com.bank.transfer.client;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

public class AccountClientConfig {

    @Bean
    RequestInterceptor serviceToken(@Value("${clients.account.token}") String token) {
        return template -> template.header("X-Service-Token", token);
    }
}
