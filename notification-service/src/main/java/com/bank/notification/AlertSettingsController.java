package com.bank.notification;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Alert settings of an account. The path looks like the one in account-service, but it is another API. */
@RestController
@RequestMapping("/api/v1/accounts/{accountId}")
public class AlertSettingsController {

    private final Map<String, Boolean> smsAlerts = new ConcurrentHashMap<>();

    @GetMapping
    public boolean get(@PathVariable String accountId) {
        return smsAlerts.getOrDefault(accountId, true);
    }

    @PutMapping
    public void update(@PathVariable String accountId, @RequestBody boolean enabled) {
        smsAlerts.put(accountId, enabled);
    }
}
