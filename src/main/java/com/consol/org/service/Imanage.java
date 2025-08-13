package com.consol.org.service;

import com.consol.org.data.document.AccountingJournal;
import com.consol.org.data.document.MakeReservation;
import com.consol.org.data.document.Transaction;
import com.consol.org.data.dto.InjectAmountRequest;

import java.util.List;

public interface Imanage {
    void regularize(String transactionNoFrom);
    void injectAmount(InjectAmountRequest request);

    List<AccountingJournal> deleteFromAccounting(String transactionNo);
    MakeReservation deleteFromReservation(String transactionNo);
    boolean deleteFromTransaction(String transactionNo);
    boolean deleteSomeInfoFromUser(MakeReservation makeReservation);
    boolean updateBanlanceFromWalletAccount(List<AccountingJournal> accountingJournalList);
    boolean updateSubscriptionHistory(MakeReservation makeReservation);
    List<Transaction> getTransactions(String transactionNo);
}
