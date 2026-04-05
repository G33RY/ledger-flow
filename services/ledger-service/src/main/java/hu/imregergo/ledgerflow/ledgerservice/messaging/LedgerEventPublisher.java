package hu.imregergo.ledgerflow.ledgerservice.messaging;

import hu.imregergo.ledgerflow.events.TransferCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LedgerEventPublisher {
    private final KafkaTemplate<String, TransferCreatedEvent> kafkaTemplate;

//    public void publishTransferCreated(TransferCreatedEvent event) {
//        kafkaTemplate.send("transfer-created", String.valueOf(event.transferId()), event);
//    }
}
