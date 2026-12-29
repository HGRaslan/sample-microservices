package com.bank.account;

import com.bank.common.ApiPaths;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiPaths.ACCOUNTS)
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping
    public List<AccountResponse> list(@RequestParam String customerId) {
        return accountService.findActive(customerId);
    }

    @GetMapping("/{accountId}")
    public AccountResponse get(@PathVariable String accountId) {
        return accountService.get(accountId);
    }

    @PostMapping("/{accountId}/debit")
    public AccountResponse debit(@PathVariable String accountId, @Valid @RequestBody AmountRequest request) {
        return accountService.debit(accountId, request);
    }

    @PostMapping("/{accountId}/credit")
    public AccountResponse credit(@PathVariable String accountId, @Valid @RequestBody AmountRequest request) {
        return accountService.credit(accountId, request);
    }
}
