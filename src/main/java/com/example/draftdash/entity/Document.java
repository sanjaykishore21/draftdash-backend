package com.example.draftdash.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.Size;

@Entity
@Table(name = "documents")
public class Document {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Document title is required")
    @Size(min = 10, max = 200, message = "Title must be between 3 and 200 characters")
    private String title;

    @NotNull(message = "Document status is required")
    @Enumerated(EnumType.STRING)
    private DocumentStatus currentStatus;

    @NotNull(message = "Workspace ID is required")
    @Column(name = "workspace_id", nullable = false)
    private Long workspaceId;



public enum DocumentStatus {

    DRAFT,
    IN_REVIEW,
    APPROVED,
    REJECTED
}

public Document(String title, DocumentStatus currentStatus) {
        this.title = title;
        this.currentStatus = currentStatus;
    }

public Document() {
        
    }



    public Long getId() {
        return id;
    }

    public Long getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(Long workspaceId) {
        this.workspaceId = workspaceId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public DocumentStatus getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(DocumentStatus currentStatus) {
        this.currentStatus = currentStatus;
    }
    
}
