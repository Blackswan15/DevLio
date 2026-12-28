package com.devlio.devlio.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devlio.devlio.entity.User;


public interface UserRepository extends JpaRepository<User,Long>{
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
