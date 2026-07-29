package com.gauri.fakejobdetector.controller;

import org.springframework.web.bind.annotation.*;
import com.gauri.fakejobdetector.service.DetectionService;
import com.gauri.fakejobdetector.model.JobRequest;
import com.gauri.fakejobdetector.model.JobResponse;

@RestController
@CrossOrigin(origins = "http://localhost:5177")
@RequestMapping("/api")
public class JobController {

    private final DetectionService service;

    public JobController(DetectionService service) {
        this.service = service;
    }

    @PostMapping("/detect")
    public JobResponse detect(@RequestBody JobRequest request) {
        return service.analyze(request.getJobDescription());
    }
}