package com.app.carrental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.carrental.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByEmail(String email);
}