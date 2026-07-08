package com.example.draftdash.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.draftdash.dto.request.SystemUserRequestDTO;
import com.example.draftdash.dto.response.SystemUserResponseDTO;
import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.SystemUserRepository;

@Service
public class SystemUserService {
    
    @Autowired
    SystemUserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public SystemUserResponseDTO createUser(SystemUserRequestDTO dto) {

    SystemUser user = new SystemUser();

    user.setUsername(dto.getUsername());
    user.setEmail(dto.getEmail());
    user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
    user.setRole(SystemUser.UserRole.valueOf(dto.getRole()));
    user.setActive(true);

    SystemUser savedUser = repository.save(user);

    return new SystemUserResponseDTO(
            savedUser.getId(),
            savedUser.getUsername(),
            savedUser.getEmail(),
            savedUser.getRole().name(),
            savedUser.isActive());
}

    public List<SystemUser> getAllUsers() {
        return repository.findAll();
    }

    public SystemUser getUserById(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public SystemUser updateUser(Long id, SystemUser user) {

        user.setId(id);

        return repository.save(user);
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
