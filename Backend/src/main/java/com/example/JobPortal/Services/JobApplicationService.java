package com.example.JobPortal.Services;

import com.example.JobPortal.models.JobApplication;
import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.JobSeeker;
import com.example.JobPortal.repositories.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    // Submit a job application
    public JobApplication submitApplication(JobApplication application) {
        return jobApplicationRepository.save(application);
    }

    // Check if user has already applied
    public boolean hasAlreadyApplied(Job job, JobSeeker jobSeeker) {
        Optional<JobApplication> existingApp = jobApplicationRepository.findByJobAndJobSeeker(job, jobSeeker);
        return existingApp.isPresent();
    }

    // Get application by ID
    public Optional<JobApplication> getApplicationById(Long id) {
        return jobApplicationRepository.findById(id);
    }

    // Get applications by job seeker
    public List<JobApplication> getApplicationsByJobSeeker(JobSeeker jobSeeker) {
        return jobApplicationRepository.findByJobSeeker(jobSeeker);
    }

    // Get applications for a job
    public List<JobApplication> getApplicationsByJob(Job job) {
        return jobApplicationRepository.findByJob(job);
    }

    // Update application status
    public JobApplication updateApplicationStatus(JobApplication application, String status) {
        application.setStatus(status);
        return jobApplicationRepository.save(application);
    }

    // Get applications by status
    public List<JobApplication> getApplicationsByStatus(String status) {
        return jobApplicationRepository.findByStatus(status);
    }

    // Get applications by job and status
    public List<JobApplication> getApplicationsByJobAndStatus(Job job, String status) {
        return jobApplicationRepository.findByJobAndStatus(job, status);
    }

    // Get applications by job seeker and status
    public List<JobApplication> getApplicationsByJobSeekerAndStatus(JobSeeker jobSeeker, String status) {
        return jobApplicationRepository.findByJobSeekerAndStatus(jobSeeker, status);
    }
}
