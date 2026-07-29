package com.gauri.fakejobdetector.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gauri.fakejobdetector.model.JobAnalysis;
import com.gauri.fakejobdetector.repository.JobAnalysisRepository;

@Service
public class JobAnalysisService {

    @Autowired
    private JobAnalysisRepository repository;

    // Save
    public JobAnalysis save(JobAnalysis jobAnalysis) {
        return repository.save(jobAnalysis);
    }

    // Get All
    public List<JobAnalysis> getAll() {
        return repository.findAll();
    }

    // Get By Id
    public Optional<JobAnalysis> getById(Long id) {
        return repository.findById(id);
    }

    // Delete
    public void delete(Long id) {
        repository.deleteById(id);
    }
}