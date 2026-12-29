package com.bank.account;

import com.bank.common.LowBalanceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LowBalancePublisher {

    private static final String ROUTING_KEY = "account.low-balance";

    private final RabbitTemplate rabbitTemplate;

    @Value("${messaging.exchange}")
    private String exchange;

    public void publish(Account account) {
        rabbitTemplate.convertAndSend(
                exchange, ROUTING_KEY, new LowBalanceEvent(account.getId(), account.getBalance()));
    }
}
