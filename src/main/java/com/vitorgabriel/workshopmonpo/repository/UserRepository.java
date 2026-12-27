package com.vitorgabriel.workshopmonpo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.vitorgabriel.workshopmonpo.domain.User;

@Repository
public interface UserRepository extends MongoRepository<User, String>{

}