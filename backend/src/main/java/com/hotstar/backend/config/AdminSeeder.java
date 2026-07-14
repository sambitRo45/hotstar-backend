package com.hotstar.backend.config;

import com.hotstar.backend.entity.Role;
import com.hotstar.backend.entity.User;
import com.hotstar.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AdminSeeder {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.name}")
    private String adminName;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public void seedAdmin() {

        boolean adminExists =
                userRepository.existsByEmail(adminEmail);

        if (adminExists) {

            System.out.println("Admin already exists");
            return;
        }

        User admin = User.builder()
                .name(adminName)
                .email(adminEmail)
                .password(passwordEncoder.encode(adminPassword))
                .role(Role.ROLE_ADMIN)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(admin);

        System.out.println("Admin seeded successfully");
    }
}