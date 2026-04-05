package hu.imregergo.ledgerflow.ledgerservice.ledger.domain;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LedgerEntryRepository extends CrudRepository<LedgerEntry, Long> {
}
