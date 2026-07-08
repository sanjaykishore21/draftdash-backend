package com.example.draftdash.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.draftdash.entity.AuditLog;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.AuditLogRepository;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public AuditLog createAuditLog(AuditLog auditLog) {
        return auditLogRepository.save(auditLog);
    }

    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }

    public AuditLog getAuditLogById(Long id) {
        return auditLogRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("AuLog ID not found with id: " + id));
    }

    public AuditLog updateAuditLog(Long id, AuditLog updatedAuditLog) {

        AuditLog existing = auditLogRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setActorId(updatedAuditLog.getActorId());
            existing.setActionType(updatedAuditLog.getActionType());
            existing.setTargetEntity(updatedAuditLog.getTargetEntity());
            existing.setTargetId(updatedAuditLog.getTargetId());
            existing.setDescription(updatedAuditLog.getDescription());

            return auditLogRepository.save(existing);
        }

        return null;
    }

    public void deleteAuditLog(Long id) {
        auditLogRepository.deleteById(id);
    }
}
