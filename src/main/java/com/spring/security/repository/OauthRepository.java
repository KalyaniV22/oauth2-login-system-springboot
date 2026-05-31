package com.spring.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.security.entity.User;

@Repository
public interface OauthRepository extends JpaRepository<User,Integer>{
  
    Optional<User> findByEmail(String email);
}
