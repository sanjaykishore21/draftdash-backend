package com.example.draftdash.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "review_cycles")
public class ReviewCycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Version ID is required")
    @Column(name = "version_id")
    private Long versionId;

    @NotNull(message = "Assigned Reviewer ID is required")
    @Column(name = "assigned_reviewer_id")
    private Long assignedReviewerId;

    

    @NotBlank(message = "Feedback notes are required")
    @Size(min = 10, max = 1000, message = "Feedback notes must be between 10 and 1000 characters")
    @Column(columnDefinition = "TEXT")
    private String feedbackNotes;


    @NotNull(message = "Review decision is required")
    @Enumerated(EnumType.STRING)
    private ReviewDecision decision;

    

    public enum ReviewDecision {
        PENDING,
        APPROVED,
        REJECTED,
        CHANGES_REQUESTED
    }

    
    public ReviewCycle() {
    }

    public ReviewCycle(Long versionId, Long assignedReviewerId,
                       ReviewDecision decision, String feedbackNotes) {
        this.versionId = versionId;
        this.assignedReviewerId = assignedReviewerId;
        this.decision = decision;
        this.feedbackNotes = feedbackNotes;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVersionId() {
        return versionId;
    }

    public void setVersionId(Long versionId) {
        this.versionId = versionId;
    }

    public Long getAssignedReviewerId() {
        return assignedReviewerId;
    }

    public void setAssignedReviewerId(Long assignedReviewerId) {
        this.assignedReviewerId = assignedReviewerId;
    }

    public ReviewDecision getDecision() {
        return decision;
    }

    public void setDecision(ReviewDecision decision) {
        this.decision = decision;
    }

    public String getFeedbackNotes() {
        return feedbackNotes;
    }

    public void setFeedbackNotes(String feedbackNotes) {
        this.feedbackNotes = feedbackNotes;
    }
}