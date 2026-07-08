package com.example.draftdash.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.draftdash.entity.ReviewCycle;
import com.example.draftdash.entity.SystemUser;
import com.example.draftdash.exception.ResourceNotFoundException;
import com.example.draftdash.repository.ReviewCycleRepository;
import com.example.draftdash.repository.SystemUserRepository;

@Service
public class ReviewCycleService {

    @Autowired
    private ReviewCycleRepository reviewCycleRepository;

    @Autowired
    private SystemUserRepository systemUserRepository;

    private SystemUser getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return systemUserRepository.findByEmail(email).orElse(null);
    }

    public ReviewCycle createReviewCycle(ReviewCycle reviewCycle) {
        return reviewCycleRepository.save(reviewCycle);
    }

    public List<ReviewCycle> getAllReviewCycles() {
        SystemUser currentUser = getCurrentUser();
        if (currentUser == null) {
            return List.of();
        }
        if (currentUser.getRole() == SystemUser.UserRole.PROJECT_DIRECTOR) {
            return reviewCycleRepository.findAll();
        }
        if (currentUser.getRole() == SystemUser.UserRole.QUALITY_REVIEWER) {
            return reviewCycleRepository.findByAssignedReviewerId(currentUser.getId());
        }
        return reviewCycleRepository.findAllByVersionAuthorId(currentUser.getId());
    }

    public ReviewCycle getReviewCycleById(Long id) {
        return reviewCycleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("ReviewCycle not found with id: " + id));
    }

    public ReviewCycle updateReviewCycle(Long id, ReviewCycle updatedReviewCycle) {

        ReviewCycle existing = reviewCycleRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setVersionId(updatedReviewCycle.getVersionId());
            existing.setAssignedReviewerId(updatedReviewCycle.getAssignedReviewerId());
            existing.setDecision(updatedReviewCycle.getDecision());
            existing.setFeedbackNotes(updatedReviewCycle.getFeedbackNotes());

            return reviewCycleRepository.save(existing);
        }

        return null;
    }

    public void deleteReviewCycle(Long id) {
        reviewCycleRepository.deleteById(id);
    }
}
