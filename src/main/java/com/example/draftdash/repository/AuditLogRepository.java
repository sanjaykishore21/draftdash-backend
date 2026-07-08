package com.example.draftdash.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.draftdash.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

}