package hu.imregergo.ledgerflow.ledgerservice.account.domain;

import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;

@Table("accounts")
@Data
public class Account {

    @Id
    private Long id;

    private String name;

    @Length(max = 3, min = 3)
    private String currency;

    private Instant createdAt;
}
