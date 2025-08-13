package com.consol.org.data.repository;

import com.consol.org.data.document.User;
import com.consol.org.data.repository.custom.UserRepositoryCustom;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface UserRepository extends MongoRepository<User, String>, UserRepositoryCustom, PagingAndSortingRepository<User, String> {
    User findByEmailOrPhone(String email, String phone);
}
