package com.bank.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SmsSender implements MessageSender {

    @Override
    public void send(String customerId, String text) {
        log.info("SMS to {}: {}", customerId, text);
    }
}
