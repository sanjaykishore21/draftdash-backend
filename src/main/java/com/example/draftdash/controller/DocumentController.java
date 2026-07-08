package com.example.draftdash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.draftdash.entity.Document;
import com.example.draftdash.service.DocumentService;

import jakarta.validation.Valid;

@RestController
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping("/createdocument")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public Document createDocument(@Valid @RequestBody Document document) {
        return documentService.createDocument(document);
    }

    @GetMapping("/getalldocuments")
    public List<Document> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @GetMapping("/getdocumentById/{id}")
    public Document getDocumentById(@PathVariable Long id) {
        return documentService.getDocumentById(id);
    }

    @PutMapping("/updatedocument/{id}")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public Document updateDocument(@PathVariable Long id,
                                   @RequestBody Document document) {
        return documentService.updateDocument(id, document);
    }

    @DeleteMapping("/deletedocument/{id}")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public String deleteDocument(@PathVariable Long id) {
        documentService.deleteDocument(id);
        return "Document deleted successfully";
    }
}