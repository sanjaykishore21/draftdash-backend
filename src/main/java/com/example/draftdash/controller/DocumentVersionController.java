package com.example.draftdash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.draftdash.entity.DocumentVersion;
import com.example.draftdash.service.DocumentVersionService;

import jakarta.validation.Valid;

@RestController
public class DocumentVersionController {

    @Autowired
    private DocumentVersionService documentVersionService;


    @PostMapping("/createdocumentversion")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public DocumentVersion createDocumentVersion(@Valid @RequestBody DocumentVersion documentVersion) {
        return documentVersionService.createDocumentVersion(documentVersion);
    }

    @GetMapping("/getalldocumentversion")
    public List<DocumentVersion> getAllDocumentVersions() {
        return documentVersionService.getAllDocumentVersions();
    }

    @GetMapping("/getdocumentversionbyid/{id}")
    public DocumentVersion getDocumentVersionById(@PathVariable Long id) {
        return documentVersionService.getDocumentVersionById(id);
    }

    
    @PutMapping("/updatedocumentversion/{id}")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public DocumentVersion updateDocumentVersion(@PathVariable Long id,
            @RequestBody DocumentVersion documentVersion) {

        return documentVersionService.updateDocumentVersion(id, documentVersion);
    }

    @DeleteMapping("/deletedocumentversion/{id}")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public void deleteDocumentVersion(@PathVariable Long id) {
        documentVersionService.deleteDocumentVersion(id);
    }
}