package com.example.draftdash.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.draftdash.entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    @Query("SELECT DISTINCT d FROM Document d JOIN DocumentVersion v ON v.documentId = d.id WHERE v.authorId = :authorId")
    List<Document> findAllByAuthorId(@Param("authorId") Long authorId);

    List<Document> findByWorkspaceId(Long workspaceId);
}
