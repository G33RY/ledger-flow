package hu.imregergo.ledgerflow.ledgerservice.account.domain;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;

@Repository
public interface AccountBalanceRepository extends CrudRepository<AccountBalance, Long> {


    @Query("SELECT ab.balance FROM account_balances ab WHERE ab.account_id = :accountId FOR UPDATE")
    Optional<BigDecimal> getBalanceAndLock(@Param("accountId") Long accountId);


    @Modifying
    @Query("UPDATE account_balances SET balance = (balance + :balance), updated_at = :now WHERE account_id = :accountId")
    void addToBalance(@Param("accountId") Long accountId, @Param("balance") BigDecimal balance, @Param("now") Instant now);

}
