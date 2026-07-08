package com.example.draftdash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.draftdash.entity.AuditLog;
import com.example.draftdash.service.AuditLogService;

import jakarta.validation.Valid;

@RestController
@PreAuthorize("hasRole('PROJECT_DIRECTOR')")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @PostMapping("/createauditlog")
    public AuditLog createAuditLog(@Valid @RequestBody AuditLog auditLog) {
        return auditLogService.createAuditLog(auditLog);
    }

    @GetMapping("/getallauditlogs")
    public List<AuditLog> getAllAuditLogs() {
        return auditLogService.getAllAuditLogs();
    }

    @GetMapping("/getauditlogbyid/{id}")
    public AuditLog getAuditLogById(@PathVariable Long id) {
        return auditLogService.getAuditLogById(id);
    }

    @PutMapping("/updateauditlog/{id}")
    public AuditLog updateAuditLog(@PathVariable Long id,
                                   @RequestBody AuditLog auditLog) {
        return auditLogService.updateAuditLog(id, auditLog);
    }

    @DeleteMapping("/deleteauditlog/{id}")
    public void deleteAuditLog(@PathVariable Long id) {
        auditLogService.deleteAuditLog(id);
    }
}