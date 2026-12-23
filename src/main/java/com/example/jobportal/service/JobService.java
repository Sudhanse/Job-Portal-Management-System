package com.example.jobportal.service;

import com.example.jobportal.entity.Job;
import com.example.jobportal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    public Job addJob(Job job) {
        return repository.save(job);
    }

    public List<Job> getJobs() {
        return repository.findAll();
    }

    public Job getJob(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public Job updateJob(Long id, Job job) {
        Job existing = getJob(id);

        existing.setTitle(job.getTitle());
        existing.setCompany(job.getCompany());
        existing.setLocation(job.getLocation());
        existing.setJobType(job.getJobType());
        existing.setDescription(job.getDescription());
        existing.setSalary(job.getSalary());

        return repository.save(existing);
    }

    public void deleteJob(Long id) {
        repository.deleteById(id);
    }

    public List<Job> searchJobs(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}

