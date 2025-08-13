package com.consol.org.data.repository.impl;

import com.consol.org.data.repository.custom.MakeReservationRepositoryCustom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;

public class MakeReservationRepositoryImpl implements MakeReservationRepositoryCustom {

    @Autowired
    MongoTemplate mongoTemplate;
}
