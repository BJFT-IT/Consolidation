package com.consol.org.data.repository;

import com.consol.org.data.document.WalletAccount;
import com.consol.org.data.repository.custom.WalletAccountRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface WalletAccountRepository extends MongoRepository<WalletAccount, String>, WalletAccountRepositoryCustom, PagingAndSortingRepository<WalletAccount, String> {
    WalletAccount findByAccountNumber(String accountNumber);
}
