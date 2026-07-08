package com.example.draftdash.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.repository.SystemUserRepository;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final SystemUserRepository systemUserRepository;

    public CustomUserDetailsService(
            SystemUserRepository systemUserRepository) {

        this.systemUserRepository = systemUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        SystemUser user = systemUserRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "User not found with email: " + email));

        return User.builder()
                .username(user.getEmail())
                .password(user.getPasswordHash())
                .roles(user.getRole().name())
                .build();
    }
}