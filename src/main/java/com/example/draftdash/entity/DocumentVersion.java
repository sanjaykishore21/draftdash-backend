package com.example.draftdash.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "document_versions")
public class DocumentVersion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Document ID is required")
    @Column(name = "document_id")
    private Long documentId;

    @Min(value = 1, message = "Version number must be at least 1")
    private Integer versionNumber;

    @NotBlank(message = "Content is required")
    @Size(min = 10, max = 50000, message = "Content must be between 10 and 50000 characters")
    @Column(columnDefinition = "LONGTEXT")
    private String contentDelta;

    @NotBlank(message = "Commit message is required")
    @Size(min = 5, max = 255, message = "Commit message must be between 5 and 255 characters")
    private String commitMessage;

    @NotNull(message = "Author ID is required")
    @Column(name = "author_id", nullable = false)
    private Long authorId;

    
    public DocumentVersion(Long documentId, Integer versionNumber, String contentDelta, String commitMessage,
            Long authorId) {
        this.documentId = documentId;
        this.versionNumber = versionNumber;
        this.contentDelta = contentDelta;
        this.commitMessage = commitMessage;
        this.authorId = authorId;
    }


    public DocumentVersion() {
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Integer getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getContentDelta() {
        return contentDelta;
    }

    public void setContentDelta(String contentDelta) {
        this.contentDelta = contentDelta;
    }

    public String getCommitMessage() {
        return commitMessage;
    }

    public void setCommitMessage(String commitMessage) {
        this.commitMessage = commitMessage;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }
}