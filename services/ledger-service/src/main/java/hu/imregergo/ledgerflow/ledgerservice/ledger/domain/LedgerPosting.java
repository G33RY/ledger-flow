package hu.imregergo.ledgerflow.ledgerservice.ledger.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("ledger_postings")
@Data
public class LedgerPosting {

    @Id
    private Long id;
    private Instant createdAt;
}
