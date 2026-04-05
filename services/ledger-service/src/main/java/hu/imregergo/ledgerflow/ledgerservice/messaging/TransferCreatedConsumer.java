package hu.imregergo.ledgerflow.ledgerservice.messaging;

import hu.imregergo.ledgerflow.events.TransferCreatedEvent;
import hu.imregergo.ledgerflow.ledgerservice.ledger.application.LedgerPostingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class TransferCreatedConsumer {

    private final LedgerPostingService ledgerPostingService;

    @KafkaListener(topics = "transfer-created", groupId = "ledger-service")
    @Transactional
    public void consume(TransferCreatedEvent msg) {
        ledgerPostingService.createPostings(msg);
    }
}
