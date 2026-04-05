package hu.imregergo.ledgerflow.ledgerservice.account.application;

import hu.imregergo.ledgerflow.ledgerservice.account.domain.AccountBalanceRepository;
import hu.imregergo.ledgerflow.ledgerservice.account.error.AccountNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Clock;

@Service
@RequiredArgsConstructor
public class BalanceService {

    private final AccountBalanceRepository accountBalanceRepository;
    private final Clock clock;

    public BigDecimal getBalanceAndLock(Long accountId) {
        return accountBalanceRepository.getBalanceAndLock(accountId).orElseThrow(AccountNotFoundException::new);
    }

    @Transactional
    public void addToBalance(Long accountId, BigDecimal amount) {
        accountBalanceRepository.addToBalance(accountId, amount, clock.instant());
    }






}
