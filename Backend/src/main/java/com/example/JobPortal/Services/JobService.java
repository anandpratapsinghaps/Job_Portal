package com.example.JobPortal.Services;

import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.Recruiter;
import com.example.JobPortal.repositories.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // Create a new job
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    // Get all active jobs
    public List<Job> getAllActiveJobs() {
        return jobRepository.findByActiveTrue();
    }

    // Get job by ID
    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    // Get jobs by recruiter
    public List<Job> getJobsByRecruiter(Recruiter recruiter) {
        return jobRepository.findByRecruiter(recruiter);
    }

    // Update a job
    public Job updateJob(Job job) {
        return jobRepository.save(job);
    }

    // Delete a job (soft delete by setting active to false)
    public void deleteJob(Long id) {
        Optional<Job> jobOpt = jobRepository.findById(id);
        if (jobOpt.isPresent()) {
            Job job = jobOpt.get();
            job.setActive(false);
            jobRepository.save(job);
        }
    }

    // Search jobs by keyword
    public List<Job> searchJobs(String keyword) {
        return jobRepository.searchJobs(keyword);
    }

    // Find jobs by location
    public List<Job> findJobsByLocation(String location) {
        return jobRepository.findByLocationContainingIgnoreCase(location);
    }

    // Find jobs by job type
    public List<Job> findJobsByType(String jobType) {
        return jobRepository.findByJobType(jobType);
    }

    // Find jobs by skills
    public List<Job> findJobsBySkills(String skill) {
        return jobRepository.findBySkillsContaining(skill);
    }
}