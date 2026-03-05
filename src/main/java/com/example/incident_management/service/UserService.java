package com.example.incident_management.service;

import com.example.incident_management.dto.RegisterRequest;
import com.example.incident_management.enums.Role;
import com.example.incident_management.model.User;
import com.example.incident_management.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User(
                request.email,
                request.name,
                passwordEncoder.encode(request.password),
                Role.USER
        );

        return userRepository.save(user);
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));
    }

    public User getByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));
    }

    public User authenticate(String email, String password) {
        User user = getByEmail(email);

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return user;
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional
    public User promoteToManager(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(Role.MANAGER);
        return userRepository.save(user);
    }

    @Transactional
    public User demoteToUser(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(Role.USER);
        return userRepository.save(user);
    }
}
