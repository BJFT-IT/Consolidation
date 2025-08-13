package com.consol.org.data.repository;

import com.consol.org.data.document.Transaction;
import com.consol.org.data.repository.custom.TransactionRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface TransactionRepository extends MongoRepository<Transaction, String>, TransactionRepositoryCustom, PagingAndSortingRepository<Transaction, String> {
    void deleteByTransactionNo(String transactionNo);

    Transaction findByTransactionNo(String transactionNo);
}
