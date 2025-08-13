package com.consol.org.data.repository.impl;

import com.consol.org.data.document.Transaction;
import com.consol.org.data.document.sub.TransactionFilters;
import com.consol.org.data.repository.custom.TransactionRepositoryCustom;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepositoryImpl implements TransactionRepositoryCustom {

    @Autowired
    MongoTemplate mongoTemplate;

    @Override
    public List<Transaction> findAllPers(TransactionFilters filters) {
        Query query = new Query().with(Sort.by(Sort.Direction.DESC, "createdAt"));

        //

        List<Criteria> criteriaList = new ArrayList<>();

        LocalDateTime from = filters.getFrom();
        String userPhone = filters.getUserPhone();
        String userId = filters.getUserId();
        criteriaList.add(Criteria.where("createdAt").gte(from));
        //criteriaList.add(Criteria.where("user.phone").is(userPhone));
        criteriaList.add(Criteria.where("user.id").is(new ObjectId(userId)));

        //
        criteriaList.forEach(query::addCriteria);
        return this.mongoTemplate.find(query, Transaction.class);
    }

    @Override
    public Transaction getNextTransaction(String userPhone, LocalDateTime createdAt) {
        Query query = new Query().with(Sort.by(Sort.Direction.ASC, "createdAt"));

        List<Criteria> criteriaList = new ArrayList<>();

        criteriaList.add(Criteria.where("createdAt").gt(createdAt));
        criteriaList.add(Criteria.where("user.phone").is(userPhone));

        criteriaList.forEach(query::addCriteria);
        List<Transaction> transactionList = this.mongoTemplate.find(query, Transaction.class);
        return transactionList.isEmpty() ? new Transaction() : transactionList.get(0);
    }
}
