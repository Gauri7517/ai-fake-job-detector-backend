package com.gauri.fakejobdetector.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gauri.fakejobdetector.model.DashboardResponse;
import com.gauri.fakejobdetector.repository.JobAnalysisRepository;

@Service
public class DashboardService {

    @Autowired
    private JobAnalysisRepository repository;

    public DashboardResponse getDashboardData() {

        DashboardResponse response = new DashboardResponse();

        response.setTotalJobs(repository.count());

        response.setRealJobs(
                repository.countByResult("Real Job ✅"));

        response.setFakeJobs(
                repository.countByResult("Fake Job 🚨"));

        response.setSuspiciousJobs(
                repository.countByResult("Suspicious Job ⚠️"));

        Double avgRisk = repository.getAverageRiskScore();

        response.setAverageRiskScore(
                avgRisk == null ? 0 : Math.round(avgRisk * 100.0) / 100.0);

        return response;
    }
}