package hu.imregergo.ledgerflow.ledgerservice.account.application;

import hu.imregergo.ledgerflow.ledgerservice.account.domain.Account;
import hu.imregergo.ledgerflow.ledgerservice.account.domain.AccountBalance;
import hu.imregergo.ledgerflow.ledgerservice.account.domain.AccountBalanceRepository;
import hu.imregergo.ledgerflow.ledgerservice.account.domain.AccountRepository;
import hu.imregergo.ledgerflow.ledgerservice.account.error.AccountNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Clock;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final Clock clock;
    private final AccountRepository accountRepository;
    private final AccountBalanceRepository accountBalanceRepository;

    public Optional<Account> getAccountById(Long accountId) {
        return accountRepository.findById(accountId);
    }

    public Account getAccountThrows(Long accountId) {
        return accountRepository.findById(accountId).orElseThrow(AccountNotFoundException::new);
    }


    @Transactional
    public Account createAccount(String name, String currencyId) {
        Account account = new Account();
        account.setName(name);
        account.setCurrency(currencyId);
        account.setCreatedAt(clock.instant());
        Account savedAccount = accountRepository.save(account);


        // Create initial balance for the account
        AccountBalance balance = new AccountBalance();
        balance.setCreatedAt(clock.instant());
        balance.setUpdatedAt(clock.instant());
        balance.setAccountId(savedAccount.getId());
        balance.setBalance(BigDecimal.ZERO);
        accountBalanceRepository.save(balance);

        return savedAccount;
    }
}
