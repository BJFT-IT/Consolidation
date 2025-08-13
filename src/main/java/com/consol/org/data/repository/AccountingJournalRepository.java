package com.consol.org.data.repository;

import com.consol.org.data.document.AccountingJournal;
import com.consol.org.data.repository.custom.AccountingJournalRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface AccountingJournalRepository extends MongoRepository<AccountingJournal, String>, AccountingJournalRepositoryCustom, PagingAndSortingRepository<AccountingJournal, String> {
    List<AccountingJournal> findByTransactionNo(String transactionNo);

    void deleteByTransactionNo(String transactionNo);
}
