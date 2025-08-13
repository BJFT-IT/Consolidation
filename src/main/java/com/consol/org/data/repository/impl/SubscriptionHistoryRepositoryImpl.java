package com.consol.org.data.repository.impl;

import com.consol.org.data.define.BjftState;
import com.consol.org.data.document.SubscriptionHistory;
import com.consol.org.data.document.User;
import com.consol.org.data.repository.custom.SubscriptionHistoryRepositoryCustom;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class SubscriptionHistoryRepositoryImpl implements SubscriptionHistoryRepositoryCustom {

    @Autowired
    MongoTemplate mongoTemplate;

    @Override
    public SubscriptionHistory getLatestActiveSubscription(User user) {//penser à mettre un intervalle au cas ou script ne réinitialiserait pas les abonnements à OFF
        Query query = new Query();
        query.addCriteria(Criteria.where("user.id").is(new ObjectId(user.getId())));
        query.addCriteria(Criteria.where("state").is(BjftState.ON));
        query.addCriteria(Criteria.where("subscriptionPackage.investment").is(false));
        query.with(Sort.by(Sort.Direction.DESC, "consumption"));
        query.limit(1);
        return this.mongoTemplate.findOne(query, SubscriptionHistory.class);
    }
}
