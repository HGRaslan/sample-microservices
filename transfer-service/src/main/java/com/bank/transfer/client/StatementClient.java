package com.bank.transfer.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Old client. No code calls it any more. */
@FeignClient(name = "statement-service", url = "${clients.statement.url}")
public interface StatementClient {

    @GetMapping("/api/v1/accounts/{accountId}")
    String getStatement(@PathVariable("accountId") String accountId);
}
