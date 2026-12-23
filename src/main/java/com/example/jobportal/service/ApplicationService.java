package com.example.jobportal.service;

import com.example.jobportal.entity.*;
import com.example.jobportal.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public ApplicationService(
            ApplicationRepository applicationRepository,
            UserRepository userRepository,
            JobRepository jobRepository) {

        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    public JobApplication apply(Long userId, Long jobId) {

        if (applicationRepository.existsByUserIdAndJobId(userId, jobId)) {
            throw new RuntimeException("Already applied");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        JobApplication application = new JobApplication();
        application.setUser(user);
        application.setJob(job);

        return applicationRepository.save(application);
    }

    public List<JobApplication> getApplications(Long userId) {
        return applicationRepository.findByUserId(userId);
    }
}

