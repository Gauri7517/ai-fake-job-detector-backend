package com.gauri.fakejobdetector.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gauri.fakejobdetector.model.JobAnalysis;
import com.gauri.fakejobdetector.service.JobAnalysisService;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobAnalysisController {

    @Autowired
    private JobAnalysisService service;

    // Save Job Analysis
    @PostMapping
    public JobAnalysis save(@RequestBody JobAnalysis jobAnalysis) {
        return service.save(jobAnalysis);
    }

    // Get All Jobs
    @GetMapping
    public List<JobAnalysis> getAll() {
        return service.getAll();
    }

    // Get Job By ID
    @GetMapping("/{id}")
    public Optional<JobAnalysis> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Delete Job
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Job deleted successfully.";
    }
}