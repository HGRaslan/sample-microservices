package com.bank.transfer.client;

import com.bank.common.ApiPaths;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "account-service", url = "${clients.account.url}", configuration = AccountClientConfig.class)
public interface AccountClient {

    @PostMapping("/api/v1/accounts/{id}/debit")
    void debit(@PathVariable("id") String id, @RequestBody AmountRequest request);

    @PostMapping(ApiPaths.ACCOUNT_CREDIT)
    void credit(@PathVariable("id") String id, @RequestBody AmountRequest request);
}
