package com.example.draftdash.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Id;


@Entity
@Table(name = "workspaces")
public class Workspace {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Workspace name is required")
    @Size(min = 3, max = 100, message = "Workspace name must be between 3 and 100 characters")
    @Column(name = "workspace_name")
    private String name;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 500, message = "Description must be between 10 and 500 characters")
    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Capacity limit is required")
    @Min(value = 1, message = "Capacity limit must be at least 1")
    @Max(value = 10000, message = "Capacity limit cannot exceed 10000")
    private Integer capacityLimit;

    @NotNull(message = "Workspace status is required")
    @Enumerated(EnumType.STRING)
    private WorkspaceStatus status;

    public enum WorkspaceStatus {
    ACTIVE,
    INACTIVE,
    ARCHIVED   
    }

   

    public Workspace() {
    }

    public Workspace(String name, String description, Integer capacityLimit,WorkspaceStatus status, SystemUser owner) {
    this.name = name;
    this.description = description;
    this.capacityLimit = capacityLimit;
    this.status = status;
}

    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getCapacityLimit() {
        return capacityLimit;
    }

    public void setCapacityLimit(Integer capacityLimit) {
        this.capacityLimit = capacityLimit;
    }

    public WorkspaceStatus getStatus() {
        return status;
    }

    public void setStatus(WorkspaceStatus status) {
        this.status = status;
    }

    
    
    
}
