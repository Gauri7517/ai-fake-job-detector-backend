package com.gauri.fakejobdetector.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.gauri.fakejobdetector.model.JobAnalysis;

@Repository
public interface JobAnalysisRepository extends JpaRepository<JobAnalysis, Long> {

    long countByResult(String result);

    @Query("SELECT AVG(j.riskScore) FROM JobAnalysis j")
    Double getAverageRiskScore();
}