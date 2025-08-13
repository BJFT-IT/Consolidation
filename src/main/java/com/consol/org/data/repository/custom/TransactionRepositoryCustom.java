package com.consol.org.data.repository.custom;

import com.consol.org.data.document.Transaction;
import com.consol.org.data.document.sub.TransactionFilters;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepositoryCustom {
    List<Transaction> findAllPers(TransactionFilters transactionFilters);

    Transaction getNextTransaction(String userPhone, LocalDateTime createdAt);
}
