package com.bank.notification;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailSender implements MessageSender {

    @Override
    public void send(String customerId, String text) {
        log.info("Email to {}: {}", customerId, text);
    }
}
