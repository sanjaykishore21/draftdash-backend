package com.example.draftdash.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.draftdash.entity.Document;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.DocumentRepository;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public Document createDocument(Document document) {
        return documentRepository.save(document);
    }

    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    public Document getDocumentById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DocumentService not found with id: " + id));
    }

    public Document updateDocument(Long id, Document document) {

        Document existing = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        existing.setTitle(document.getTitle());
        existing.setCurrentStatus(document.getCurrentStatus());

        return documentRepository.save(existing);
    }

    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }
}