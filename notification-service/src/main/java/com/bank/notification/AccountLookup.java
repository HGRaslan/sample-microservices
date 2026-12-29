package com.bank.notification;

import com.bank.common.ApiPaths;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class AccountLookup {

    private final WebClient webClient;

    public AccountLookup(WebClient.Builder builder, @Value("${services.accounts.base-url}") String baseUrl) {
        this.webClient = builder.baseUrl(baseUrl).build();
    }

    public String findCustomerId(String accountId) {
        return webClient
                .get()
                .uri(ApiPaths.ACCOUNT_BY_ID, accountId)
                .retrieve()
                .bodyToMono(AccountView.class)
                .map(AccountView::customerId)
                .block();
    }

    record AccountView(String customerId) {}
}
