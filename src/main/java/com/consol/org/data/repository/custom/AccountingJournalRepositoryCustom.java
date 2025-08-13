package com.consol.org.data.repository.custom;

import com.consol.org.data.document.AccountingJournal;
import com.consol.org.data.document.WalletAccount;

import java.time.LocalDateTime;
import java.util.List;

public interface AccountingJournalRepositoryCustom {

    List<AccountingJournal> findAllFromParticularDate(WalletAccount walletAccount, LocalDateTime dateFrom);

    AccountingJournal findFromNextTrx(WalletAccount walletAccount, LocalDateTime trxDateToUse);
}
