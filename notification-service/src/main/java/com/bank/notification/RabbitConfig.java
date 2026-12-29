package com.bank.notification;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    static final String LOW_BALANCE_QUEUE = "notification.low-balance";

    @Bean
    TopicExchange bankExchange(@Value("${messaging.exchange}") String exchange) {
        return new TopicExchange(exchange);
    }

    @Bean
    Queue lowBalanceQueue() {
        return new Queue(LOW_BALANCE_QUEUE);
    }

    @Bean
    Binding lowBalanceBinding(Queue lowBalanceQueue, TopicExchange bankExchange) {
        return BindingBuilder.bind(lowBalanceQueue).to(bankExchange).with("account.*");
    }
}
