package com.example.draftdash.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.example.draftdash.entity.ReviewCycle;
import com.example.draftdash.service.ReviewCycleService;

import jakarta.validation.Valid;

@RestController
public class ReviewCycleController {

    @Autowired
    private ReviewCycleService reviewCycleService;

    @PostMapping("/createreviewcycle")
    @PreAuthorize("hasAnyRole('CONTENT_CREATOR', 'PROJECT_DIRECTOR')")
    public ReviewCycle createReviewCycle(@Valid @RequestBody ReviewCycle reviewCycle) {
        return reviewCycleService.createReviewCycle(reviewCycle);
    }

    @GetMapping("/getallreviewcycles")
    public List<ReviewCycle> getAllReviewCycles() {
        return reviewCycleService.getAllReviewCycles();
    }

    @GetMapping("/getreviewcyclebyid/{id}")
    public ReviewCycle getReviewCycleById(@PathVariable Long id) {
        return reviewCycleService.getReviewCycleById(id);
    }

    @PutMapping("/updatereviewcycle/{id}")
    @PreAuthorize("hasAnyRole('QUALITY_REVIEWER', 'PROJECT_DIRECTOR')")
    public ReviewCycle updateReviewCycle(@PathVariable Long id,
                                         @RequestBody ReviewCycle reviewCycle) {
        return reviewCycleService.updateReviewCycle(id, reviewCycle);
    }

    @DeleteMapping("/deletereviewcycle/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public void deleteReviewCycle(@PathVariable Long id) {
        reviewCycleService.deleteReviewCycle(id);
    }
}
