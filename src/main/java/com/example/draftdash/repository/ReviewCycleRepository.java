package com.example.draftdash.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.draftdash.entity.ReviewCycle;

public interface ReviewCycleRepository extends JpaRepository<ReviewCycle, Long> {

    List<ReviewCycle> findByAssignedReviewerId(Long assignedReviewerId);

    @Query("SELECT r FROM ReviewCycle r JOIN DocumentVersion v ON r.versionId = v.id WHERE v.authorId = :authorId")
    List<ReviewCycle> findAllByVersionAuthorId(@Param("authorId") Long authorId);
}