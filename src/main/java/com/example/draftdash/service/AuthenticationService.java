package com.example.draftdash.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.draftdash.dto.request.LoginRequestDTO;
import com.example.draftdash.dto.request.RegisterRequestDTO;
import com.example.draftdash.dto.response.LoginResponseDTO;
import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.repository.SystemUserRepository;
import com.example.draftdash.security.JwtService;

@Service
public class AuthenticationService {

    @Autowired
    private SystemUserRepository systemUserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    // Register User
    public String register(RegisterRequestDTO request) {

        if (systemUserRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        SystemUser user = new SystemUser();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // Your entity uses passwordHash
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));

        // Set user role based on request or default to CONTENT_CREATOR
        if (request.getRole() != null) {
            user.setRole(SystemUser.UserRole.valueOf(request.getRole()));
        } else {
            user.setRole(SystemUser.UserRole.CONTENT_CREATOR);
        }

        user.setActive(true);

        systemUserRepository.save(user);

        return "User Registered Successfully";
    }

    // Login User
    public LoginResponseDTO login(LoginRequestDTO request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        SystemUser user = systemUserRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

       

        String token = jwtService.generateToken(request.getEmail());

        return new LoginResponseDTO(
                token,
                user.getUsername(),
                user.getRole().name()
        );
    }
}