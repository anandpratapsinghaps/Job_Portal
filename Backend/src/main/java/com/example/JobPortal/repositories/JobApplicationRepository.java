package com.example.JobPortal.repositories;

import com.example.JobPortal.models.JobApplication;
import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    
    // Find applications by job seeker
    List<JobApplication> findByJobSeeker(JobSeeker jobSeeker);
    
    // Find applications for a specific job
    List<JobApplication> findByJob(Job job);
    
    // Find if a job seeker has already applied to a specific job
    Optional<JobApplication> findByJobAndJobSeeker(Job job, JobSeeker jobSeeker);
    
    // Find applications by status
    List<JobApplication> findByStatus(String status);
    
    // Find applications by job and status
    List<JobApplication> findByJobAndStatus(Job job, String status);
    
    // Find applications by job seeker and status
    List<JobApplication> findByJobSeekerAndStatus(JobSeeker jobSeeker, String status);
}