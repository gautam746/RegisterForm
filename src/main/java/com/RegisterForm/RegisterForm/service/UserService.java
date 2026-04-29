package com.RegisterForm.RegisterForm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.RegisterForm.RegisterForm.entity.User;
import com.RegisterForm.RegisterForm.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        repo.save(user);

        return "Registered Successfully";
    }
}