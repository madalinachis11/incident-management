//package com.example.incident_management.config;
//
//import com.example.incident_management.enums.Role;
//import com.example.incident_management.model.User;
//import com.example.incident_management.repository.UserRepository;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//@Configuration
//public class DataInitializer {
//
//    @Bean
//    CommandLineRunner initAdmin(UserRepository userRepository,
//                                PasswordEncoder passwordEncoder) {
//        return args -> {
//            if (userRepository.findAll().stream()
//                    .noneMatch(u -> "ADMIN".equals(u.getRole()))) {
//
//                User admin = new User();
//                admin.setEmail("admin@local");
//                admin.setName("System Admin");
//                admin.setPasswordHash(passwordEncoder.encode("admin"));
//                admin.setRole(Role.ADMIN);
//
//                userRepository.save(admin);
//            }
//        };
//    }
//}
