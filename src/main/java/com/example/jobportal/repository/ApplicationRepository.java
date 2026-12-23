package com.example.jobportal.repository;

import com.example.jobportal.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByUserId(Long userId);

    boolean existsByUserIdAndJobId(Long userId, Long jobId);
}