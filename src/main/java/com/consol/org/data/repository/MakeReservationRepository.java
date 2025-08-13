package com.consol.org.data.repository;

import com.consol.org.data.document.MakeReservation;
import com.consol.org.data.repository.custom.MakeReservationRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface MakeReservationRepository extends MongoRepository<MakeReservation, String>, MakeReservationRepositoryCustom, PagingAndSortingRepository<MakeReservation, String> {
    MakeReservation findByTransactionNo(String transactionNo);

    void deleteByTransactionNo(String transactionNo);
}
