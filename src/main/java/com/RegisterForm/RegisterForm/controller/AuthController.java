package com.RegisterForm.RegisterForm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.RegisterForm.RegisterForm.entity.User;
import com.RegisterForm.RegisterForm.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        return service.register(user);
    }
}