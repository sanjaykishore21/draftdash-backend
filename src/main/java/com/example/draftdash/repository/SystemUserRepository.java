package com.example.draftdash.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.draftdash.entity.SystemUser;

public interface SystemUserRepository extends JpaRepository<SystemUser, Long> {

    Optional<SystemUser> findByEmail(String email);

}