package com.example.draftdash.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.repository.SystemUserRepository;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final SystemUserRepository systemUserRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(SystemUserRepository systemUserRepository, PasswordEncoder passwordEncoder) {
        this.systemUserRepository = systemUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Seed Project Director
        seedUser("director@draftdash.com", "Director John", SystemUser.UserRole.PROJECT_DIRECTOR);

        // Seed Content Creator
        seedUser("creator@draftdash.com", "Creator Alice", SystemUser.UserRole.CONTENT_CREATOR);

        // Seed Quality Reviewer
        seedUser("reviewer@draftdash.com", "Reviewer Bob", SystemUser.UserRole.QUALITY_REVIEWER);
    }

    private void seedUser(String email, String username, SystemUser.UserRole role) {
        if (systemUserRepository.findByEmail(email).isEmpty()) {
            SystemUser user = new SystemUser();
            user.setEmail(email);
            user.setUsername(username);
            user.setPasswordHash(passwordEncoder.encode("123456")); // Default test password matching frontend
            user.setRole(role);
            user.setActive(true);
            systemUserRepository.save(user);
            System.out.println("Seeded test user: " + email + " with role: " + role);
        }
    }
}
