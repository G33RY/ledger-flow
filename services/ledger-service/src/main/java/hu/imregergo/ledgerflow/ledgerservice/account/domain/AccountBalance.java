package hu.imregergo.ledgerflow.ledgerservice.account.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.Instant;

@Table("account_balances")
@Data
public class AccountBalance {

    @Id
    private Long id;

    private Long accountId;

    private BigDecimal balance;

    private Instant createdAt;
    private Instant updatedAt;
}
