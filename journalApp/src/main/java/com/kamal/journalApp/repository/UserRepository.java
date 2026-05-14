package com.kamal.journalApp.repository;

import com.kamal.journalApp.entity.JournalEntry;
import com.kamal.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUsername(String username);
}
