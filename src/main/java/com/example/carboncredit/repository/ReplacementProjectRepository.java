package com.example.carboncredit.repository;

import com.example.carboncredit.model.ReplacementProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReplacementProjectRepository extends JpaRepository<ReplacementProject, Integer> {
    ReplacementProject findReplacementProjectByReplacementprojectId(Integer replacementprojectId);
    ReplacementProject getReplacementProjectByProjectProjectId(Integer projectId);
}
