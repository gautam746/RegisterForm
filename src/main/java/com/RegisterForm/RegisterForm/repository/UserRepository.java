package com.RegisterForm.RegisterForm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RegisterForm.RegisterForm.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}