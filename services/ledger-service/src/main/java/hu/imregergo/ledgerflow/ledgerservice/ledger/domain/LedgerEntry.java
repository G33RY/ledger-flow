package hu.imregergo.ledgerflow.ledgerservice.ledger.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Table("ledger_entries")
@Data
public class LedgerEntry {

    @Id
    private Long id;

    private Long accountId;
    private Long transferId;

    private BigDecimal amount;

    private Instant createdAt;
}
