package com.bank.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationService {

    private final AccountLookup accountLookup;
    private final MessageSender sender;

    public NotificationService(AccountLookup accountLookup, @Qualifier("smsSender") MessageSender sender) {
        this.accountLookup = accountLookup;
        this.sender = sender;
    }

    public void notifyOwner(String accountId, String text) {
        String customerId = accountLookup.findCustomerId(accountId);
        log.info("Sending a message to customer {}", customerId);
        sender.send(customerId, text);
    }
}
