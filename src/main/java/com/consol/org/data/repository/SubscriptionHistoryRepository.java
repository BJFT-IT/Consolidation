package com.consol.org.data.repository;

import com.consol.org.data.document.SubscriptionHistory;
import com.consol.org.data.repository.custom.SubscriptionHistoryRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface SubscriptionHistoryRepository extends MongoRepository<SubscriptionHistory, String>, SubscriptionHistoryRepositoryCustom, PagingAndSortingRepository<SubscriptionHistory, String> {

}
