package com.consol.org.data.repository.impl;

import com.consol.org.data.repository.custom.WalletAccountRepositoryCustom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;

public class WalletAccountRepositoryImpl implements WalletAccountRepositoryCustom {

    @Autowired
    MongoTemplate mongoTemplate;
}
