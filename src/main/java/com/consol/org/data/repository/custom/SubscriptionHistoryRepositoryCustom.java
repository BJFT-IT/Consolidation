package com.consol.org.data.repository.custom;

import com.consol.org.data.document.SubscriptionHistory;
import com.consol.org.data.document.User;

public interface SubscriptionHistoryRepositoryCustom {
    SubscriptionHistory getLatestActiveSubscription(User user);
}
