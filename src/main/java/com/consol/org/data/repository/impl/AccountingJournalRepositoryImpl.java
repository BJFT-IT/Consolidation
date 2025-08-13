package com.consol.org.data.repository.impl;

import com.consol.org.data.document.AccountingJournal;
import com.consol.org.data.document.WalletAccount;
import com.consol.org.data.repository.custom.AccountingJournalRepositoryCustom;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.util.List;

public class AccountingJournalRepositoryImpl implements AccountingJournalRepositoryCustom {

    @Autowired
    MongoTemplate mongoTemplate;

    @Override
    public List<AccountingJournal> findAllFromParticularDate(WalletAccount walletAccount, LocalDateTime dateFrom) {
        Criteria dateFilter = new Criteria("createdAt").gte(dateFrom);
        Criteria walletId = new Criteria("walletAccount.$id").is(new ObjectId(walletAccount.getId()));
        Criteria allFilter = new Criteria().andOperator(dateFilter, walletId);
        Query query = new Query(allFilter).with(Sort.by(Sort.Direction.ASC, "createdAt"));
        return this.mongoTemplate.find(query, AccountingJournal.class);
    }

    @Override
    public AccountingJournal findFromNextTrx(WalletAccount walletAccount, LocalDateTime trxDateToUse) {
        Criteria dateFilter = new Criteria("createdAt").gte(trxDateToUse);
        Criteria walletId = new Criteria("walletAccount.$id").is(new ObjectId(walletAccount.getId()));
        Criteria allFilter = new Criteria().andOperator(dateFilter, walletId);
        Query query = new Query(allFilter).with(Sort.by(Sort.Direction.ASC, "createdAt")).limit(1);
        List<AccountingJournal> list = this.mongoTemplate.find(query, AccountingJournal.class);
        return list.isEmpty() ? null : list.get(0);
    }
}
