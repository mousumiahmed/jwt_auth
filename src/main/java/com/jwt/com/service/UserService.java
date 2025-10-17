package com.jwt.com.service;

import com.jwt.com.model.*;
import com.jwt.com.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔹 Create or register new user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // 🔹 Find user by username
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // 🔹 Find user by ID
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    // 🔹 Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
