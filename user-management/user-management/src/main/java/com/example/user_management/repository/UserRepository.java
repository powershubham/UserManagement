package com.example.user_management.repository;

import com.example.user_management.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {
    // CRUD methods are available by default
}
