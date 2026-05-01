package com.lifebox.repository;

import com.lifebox.entity.LearningProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LearningProjectRepository extends JpaRepository<LearningProject, Long> {
    List<LearningProject> findByIsActiveTrueOrderByCreatedAtDesc();
    List<LearningProject> findAllByOrderByCreatedAtDesc();
}
