package hu.imregergo.ledgerflow.ledgerservice.ledger.application;

import hu.imregergo.ledgerflow.events.TransferCreatedEvent;
import hu.imregergo.ledgerflow.ledgerservice.account.application.BalanceService;
import hu.imregergo.ledgerflow.ledgerservice.ledger.domain.LedgerEntry;
import hu.imregergo.ledgerflow.ledgerservice.ledger.domain.LedgerEntryRepository;
import hu.imregergo.ledgerflow.ledgerservice.ledger.domain.LedgerPosting;
import hu.imregergo.ledgerflow.ledgerservice.ledger.domain.LedgerPostingRepository;
import hu.imregergo.ledgerflow.ledgerservice.ledger.error.InsufficientFundsException;
import hu.imregergo.ledgerflow.ledgerservice.ledger.error.NegativeAmountException;
import hu.imregergo.ledgerflow.ledgerservice.ledger.error.SameAccountException;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.management.BadAttributeValueExpException;
import java.math.BigDecimal;
import java.time.Clock;

@Service
@RequiredArgsConstructor
public class LedgerPostingService {
    private final LedgerEntryRepository ledgerEntryRepository;
    private final LedgerPostingRepository ledgerPostingRepository;
    private final BalanceService balanceService;
    private final Clock clock;

    private void createLedgerEntry(Long accountId, Long transferId, BigDecimal amount) {
        LedgerEntry entry = new LedgerEntry();
        entry.setAccountId(accountId);
        entry.setTransferId(transferId);
        entry.setAmount(amount);
        entry.setCreatedAt(clock.instant());

        entry = ledgerEntryRepository.save(entry);
        balanceService.addToBalance(accountId, amount);
    }


    @Transactional
    public void createPostings(@Valid TransferCreatedEvent event) {

        if(event.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new NegativeAmountException();
        }
        if(event.fromAccountId().equals(event.toAccountId())) {
            throw new SameAccountException();
        }


        if(ledgerPostingRepository.insertIfAbsent(event.transferId(), clock.instant()) == 0) {;
            // If the insert was not successful, it means that a posting for this transfer ID already exists, so we can safely ignore this event.
            return;
        }


        BigDecimal fromBalance;
        // To prevent deadlocks, we need to ensure that we always lock accounts in the same order. We can use the account IDs to determine the locking order. The account with the smaller ID will be locked first.
        if(event.fromAccountId() < event.toAccountId()) {
            fromBalance = balanceService.getBalanceAndLock(event.fromAccountId());
            balanceService.getBalanceAndLock(event.toAccountId()); // Lock the destination account as well to prevent concurrent modifications
        }else {
            balanceService.getBalanceAndLock(event.toAccountId()); // Lock the destination account as well to prevent concurrent modifications
            fromBalance = balanceService.getBalanceAndLock(event.fromAccountId());
        }


        if(fromBalance.compareTo(event.amount()) < 0) {
            throw new InsufficientFundsException();
        }


        // Debit
        createLedgerEntry(
                event.fromAccountId(),
                event.transferId(),
                event.amount().negate()
        );

        // Credit
        createLedgerEntry(
                event.toAccountId(),
                event.transferId(),
                event.amount()
        );



    }
}
