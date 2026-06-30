package com.schemefinder.repository;

import com.schemefinder.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    // findAll(), findById(), save() etc. come for free from JpaRepository
}
