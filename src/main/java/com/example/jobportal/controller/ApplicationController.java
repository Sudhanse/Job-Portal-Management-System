package com.example.jobportal.controller;

import com.example.jobportal.entity.JobApplication;
import com.example.jobportal.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:5173")
public class ApplicationController {
    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @PostMapping("/apply/{userId}/{jobId}")
    public JobApplication apply(
            @PathVariable Long userId,
            @PathVariable Long jobId) {
        return service.apply(userId, jobId);
    }

    @GetMapping("/user/{userId}")
    public List<JobApplication> getApplications(
            @PathVariable Long userId) {
        return service.getApplications(userId);
    }
}
