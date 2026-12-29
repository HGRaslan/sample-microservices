package com.bank.transfer.messaging;

import com.bank.common.TransferCompletedEvent;
import com.bank.transfer.data.Transfer;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransferEventPublisher {

    private static final String FAILED_TOPIC = "transfer.failed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${topics.transfer-completed}")
    private String completedTopic;

    public void publishCompleted(Transfer transfer) {
        TransferCompletedEvent event = new TransferCompletedEvent(
                transfer.getId(),
                transfer.getFromAccount(),
                transfer.getToAccount(),
                transfer.getAmount(),
                transfer.getCurrency());
        kafkaTemplate.send(completedTopic, transfer.getId(), event);
    }

    public void publishFailed(String transferId) {
        kafkaTemplate.send(FAILED_TOPIC, transferId, transferId);
    }
}
