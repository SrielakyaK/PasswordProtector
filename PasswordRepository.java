package com.example.passwordprotector.repository;

import com.example.passwordprotector.model.PasswordEntry;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PasswordRepository extends MongoRepository<PasswordEntry, String> {
}
