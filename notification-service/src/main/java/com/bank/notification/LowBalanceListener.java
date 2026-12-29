package com.bank.notification;

import com.bank.common.LowBalanceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LowBalanceListener {

    private final NotificationService notificationService;

    @RabbitListener(queues = RabbitConfig.LOW_BALANCE_QUEUE)
    public void onLowBalance(LowBalanceEvent event) {
        notificationService.notifyOwner(event.accountId(), "Your balance is low: " + event.balance());
    }
}
