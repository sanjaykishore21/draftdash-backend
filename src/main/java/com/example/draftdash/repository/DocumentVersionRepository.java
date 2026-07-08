package com.example.draftdash.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.draftdash.entity.DocumentVersion;

public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Long> {

    List<DocumentVersion> findByAuthorId(Long authorId);
    
    List<DocumentVersion> findByDocumentId(Long documentId);
}