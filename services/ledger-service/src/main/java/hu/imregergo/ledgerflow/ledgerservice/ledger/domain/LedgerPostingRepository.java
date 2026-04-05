package hu.imregergo.ledgerflow.ledgerservice.ledger.domain;

import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
public interface LedgerPostingRepository extends CrudRepository<LedgerPosting, Long> {

    @Modifying
    @Query("INSERT INTO ledger_postings (id, created_at) VALUES (:id, :createdAt) ON CONFLICT DO NOTHING")
    int insertIfAbsent(@Param("id") Long id, @Param("createdAt") Instant createdAt);
}
