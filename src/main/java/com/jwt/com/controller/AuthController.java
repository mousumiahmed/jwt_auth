package com.jwt.com.controller;

import com.jwt.com.model.User;
import com.jwt.com.repository.UserRepository;
import com.jwt.com.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepo;

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        if (authentication.isAuthenticated()) {
            return jwtUtil.generateToken(user.getUsername());
        } else {
            throw new RuntimeException("Invalid access");
        }
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userRepo.save(user);
        return "User registered successfully!";
    }
}
