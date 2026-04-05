package hu.imregergo.ledgerflow.events;




import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public record TransferCreatedEvent(
        @NotNull Instant createdAt,
        @NotNull Long transferId,
        @NotNull Long fromAccountId,
        @NotNull Long toAccountId,
        @NotNull @Min(0) BigDecimal amount
) {
}
