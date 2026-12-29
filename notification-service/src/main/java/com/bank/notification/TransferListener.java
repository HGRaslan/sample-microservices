package com.bank.notification;

import com.bank.common.TransferCompletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferListener {

    private final NotificationService notificationService;

    @KafkaListener(topics = "${topics.transfers}", groupId = "notification-service")
    public void onTransferCompleted(TransferCompletedEvent event) {
        notificationService.notifyOwner(event.fromAccount(), "You sent " + event.amount() + " " + event.currency());
        notificationService.notifyOwner(event.toAccount(), "You received " + event.amount() + " " + event.currency());
    }
}
