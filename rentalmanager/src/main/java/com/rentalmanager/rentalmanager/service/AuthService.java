package com.rentalmanager.rentalmanager.service;

import com.rentalmanager.rentalmanager.dto.RegisterRequest;
import com.rentalmanager.rentalmanager.model.User;
import com.rentalmanager.rentalmanager.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(RegisterRequest request) {
        // 1) basic validations
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and Confirm Password do not match");
        }

        // 2) unique email check
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        // 3) build user
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone()); // keep for now since your DTO has phone
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 4) role mapping (string -> enum)
        User.Role role = User.Role.valueOf(request.getRole().toUpperCase());
        user.setRole(role);

        // 5) save
        return userRepository.save(user);
    }
}
