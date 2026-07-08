package com.example.draftdash.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.draftdash.entity.DocumentVersion;
import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.DocumentVersionRepository;
import com.example.draftdash.repository.SystemUserRepository;

@Service
public class DocumentVersionService {

    @Autowired
    private DocumentVersionRepository documentVersionRepository;

    @Autowired
    private SystemUserRepository systemUserRepository;

    private SystemUser getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return systemUserRepository.findByEmail(email).orElse(null);
    }

    public DocumentVersion createDocumentVersion(DocumentVersion documentVersion) {
        if (documentVersion.getVersionNumber() == null) {
            List<DocumentVersion> versions = documentVersionRepository.findByDocumentId(documentVersion.getDocumentId());
            int nextVersion = versions.stream()
                    .mapToInt(DocumentVersion::getVersionNumber)
                    .max()
                    .orElse(0) + 1;
            documentVersion.setVersionNumber(nextVersion);
        }
        return documentVersionRepository.save(documentVersion);
    }

    public List<DocumentVersion> getAllDocumentVersions() {
        SystemUser currentUser = getCurrentUser();
        if (currentUser == null) {
            return List.of();
        }
        if (currentUser.getRole() == SystemUser.UserRole.PROJECT_DIRECTOR || currentUser.getRole() == SystemUser.UserRole.QUALITY_REVIEWER) {
            return documentVersionRepository.findAll();
        }
        return documentVersionRepository.findByAuthorId(currentUser.getId());
    }

    public DocumentVersion getDocumentVersionById(Long id) {
        return documentVersionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("DocumentVersion not found with id: " + id));
    }

    public DocumentVersion updateDocumentVersion(Long id, DocumentVersion updatedDocumentVersion) {

        DocumentVersion existing = documentVersionRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setDocumentId(updatedDocumentVersion.getDocumentId());
            existing.setVersionNumber(updatedDocumentVersion.getVersionNumber());
            existing.setContentDelta(updatedDocumentVersion.getContentDelta());
            existing.setCommitMessage(updatedDocumentVersion.getCommitMessage());
            existing.setAuthorId(updatedDocumentVersion.getAuthorId());

            return documentVersionRepository.save(existing);
        }

        return null;
    }

    public void deleteDocumentVersion(Long id) {
        documentVersionRepository.deleteById(id);
    }
}