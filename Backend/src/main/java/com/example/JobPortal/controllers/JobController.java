//package com.example.JobPortal.controllers;
//
//import com.example.JobPortal.models.Job;
//import com.example.JobPortal.models.Recruiter;
//import com.example.JobPortal.Services.JobService;
//import com.example.JobPortal.Services.RecruiterService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/auth")
////@CrossOrigin(origins = "http://localhost:4200")
//public class JobController {
//
//    @Autowired
//    private JobService jobService;
//
//    @Autowired
//    private RecruiterService recruiterService;
//
//    // Post a new job (for recruiters)
//    @PostMapping("/jobs/post")
//    public ResponseEntity<?> postJob(@RequestBody Job job, @RequestParam Long recruiterId) {
//        Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(recruiterId);
//        if (recruiterOpt.isPresent()) {
//            job.setRecruiter(recruiterOpt.get());
//            Job savedJob = jobService.createJob(job);
//            return ResponseEntity.ok(savedJob);
//        }
//        return ResponseEntity.badRequest().body("Recruiter not found");
//    }
//
//    // Get all active jobs (for job seekers)
//    @GetMapping("/jobs")
//    public ResponseEntity<List<Job>> getAllJobs() {
//        return ResponseEntity.ok(jobService.getAllActiveJobs());
//    }
//
//    // Get job by ID
//    @GetMapping("/jobs/{id}")
//    public ResponseEntity<?> getJobById(@PathVariable Long id) {
//        Optional<Job> jobOpt = jobService.getJobById(id);
//        if (jobOpt.isPresent()) {
//            return ResponseEntity.ok(jobOpt.get());
//        }
//        return ResponseEntity.notFound().build();
//    }
//
//    // Get jobs by recruiter
//    @GetMapping("/jobs/recruiter/{recruiterId}")
//    public ResponseEntity<?> getJobsByRecruiter(@PathVariable Long recruiterId) {
//        try {
//            Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(recruiterId);
//            if (recruiterOpt.isPresent()) {
//                List<Job> jobs = jobService.getJobsByRecruiter(recruiterOpt.get());
//                return ResponseEntity.ok(jobs);
//            }
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recruiter not found");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error fetching recruiter jobs: " + e.getMessage());
//        }
//    }
//    
//
//    // Update a job (for recruiters)
//    @PutMapping("/{id}")
//    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Job job) {
//        Optional<Job> existingJobOpt = jobService.getJobById(id);
//        if (existingJobOpt.isPresent()) {
//            job.setId(id);
//            Job updatedJob = jobService.updateJob(job);
//            return ResponseEntity.ok(updatedJob);
//        }
//        return ResponseEntity.notFound().build();
//    }
//
//    // Delete a job (for recruiters)
//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
//        Optional<Job> jobOpt = jobService.getJobById(id);
//        if (jobOpt.isPresent()) {
//            jobService.deleteJob(id);
//            return ResponseEntity.ok().build();
//        }
//        return ResponseEntity.notFound().build();
//    }
//
//    // Search jobs by keyword
//    @GetMapping("/search")
//    public ResponseEntity<List<Job>> searchJobs(@RequestParam String keyword) {
//        return ResponseEntity.ok(jobService.searchJobs(keyword));
//    }
//
//    // Find jobs by location
//    @GetMapping("/location/{location}")
//    public ResponseEntity<List<Job>> findJobsByLocation(@PathVariable String location) {
//        return ResponseEntity.ok(jobService.findJobsByLocation(location));
//    }
//
//    // Find jobs by job type
//    @GetMapping("/type/{jobType}")
//    public ResponseEntity<List<Job>> findJobsByType(@PathVariable String jobType) {
//        return ResponseEntity.ok(jobService.findJobsByType(jobType));
//    }
//
//    // Find jobs by skills
//    @GetMapping("/skills/{skill}")
//    public ResponseEntity<List<Job>> findJobsBySkills(@PathVariable String skill) {
//        return ResponseEntity.ok(jobService.findJobsBySkills(skill));
//    }
//} 




package com.example.JobPortal.controllers;

import com.example.JobPortal.models.JobApplication;
import com.example.JobPortal.models.JobSeeker;
import com.example.JobPortal.Services.JobApplicationService;
import com.example.JobPortal.Services.JobSeekerService;
import java.util.stream.Collectors;


import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.Recruiter;
import com.example.JobPortal.Services.JobService;
import com.example.JobPortal.Services.RecruiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:4200")

public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private RecruiterService recruiterService;
    
    
    
 // Add these dependencies to the JobController class
    @Autowired
    private JobSeekerService jobSeekerService;
    
    @Autowired
    private JobApplicationService applicationService;


    // Get all active jobs (for job seekers)
    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllActiveJobs());
    }

    // Get job by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getJobById(@PathVariable Long id) {
        try {
            Optional<Job> jobOpt = jobService.getJobById(id);
            if (jobOpt.isPresent()) {
                return ResponseEntity.ok(jobOpt.get());
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching job: " + e.getMessage());
        }
    }

    // Post a new job (for recruiters)
    @PostMapping
    public ResponseEntity<?> postJob(@RequestBody Job job, @RequestParam Long recruiterId) {
        try {
            Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(recruiterId);
            if (recruiterOpt.isPresent()) {
                job.setRecruiter(recruiterOpt.get());
                Job savedJob = jobService.createJob(job);
                return ResponseEntity.ok(savedJob);
            }
            return ResponseEntity.badRequest().body("Recruiter not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error creating job: " + e.getMessage());
        }
    }

    // Update a job (for recruiters)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Job job) {
        try {
            Optional<Job> existingJobOpt = jobService.getJobById(id);
            if (existingJobOpt.isPresent()) {
                job.setId(id);
                Job updatedJob = jobService.updateJob(job);
                return ResponseEntity.ok(updatedJob);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating job: " + e.getMessage());
        }
    }

    // Delete a job (for recruiters)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
        try {
            Optional<Job> jobOpt = jobService.getJobById(id);
            if (jobOpt.isPresent()) {
                jobService.deleteJob(id);
                return ResponseEntity.ok().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error deleting job: " + e.getMessage());
        }
    }

    // Get jobs by recruiter
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<?> getJobsByRecruiter(@PathVariable Long recruiterId) {
        try {
            Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(recruiterId);
            if (recruiterOpt.isPresent()) {
                List<Job> jobs = jobService.getJobsByRecruiter(recruiterOpt.get());
                return ResponseEntity.ok(jobs);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recruiter not found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching recruiter jobs: " + e.getMessage());
        }
    }

    // Search jobs by keyword
    @GetMapping("/search")
    public ResponseEntity<List<Job>> searchJobs(@RequestParam String keyword) {
        return ResponseEntity.ok(jobService.searchJobs(keyword));
    }

    // Find jobs by location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Job>> findJobsByLocation(@PathVariable String location) {
        return ResponseEntity.ok(jobService.findJobsByLocation(location));
    }

    // Find jobs by job type
    @GetMapping("/type/{jobType}")
    public ResponseEntity<List<Job>> findJobsByType(@PathVariable String jobType) {
        return ResponseEntity.ok(jobService.findJobsByType(jobType));
    }

    // Find jobs by skills
    @GetMapping("/skills/{skill}")
    public ResponseEntity<List<Job>> findJobsBySkills(@PathVariable String skill) {
        return ResponseEntity.ok(jobService.findJobsBySkills(skill));
    }
    
 // This method should be added to the existing JobController class
 // Add this to com.example.JobPortal.controllers.JobController

     // Get jobs that a job seeker has applied to
     @GetMapping("/applied/{jobSeekerId}")
     public ResponseEntity<?> getAppliedJobs(@PathVariable Long jobSeekerId) {
         try {
             Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(jobSeekerId);
             if (!jobSeekerOpt.isPresent()) {
                 return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job seeker not found");
             }
             
             // Get job applications for this job seeker
             List<JobApplication> applications = applicationService.getApplicationsByJobSeeker(jobSeekerOpt.get());
             
             // Extract jobs from applications
             List<Job> appliedJobs = applications.stream()
                 .map(JobApplication::getJob)
                 .collect(Collectors.toList());
             
             return ResponseEntity.ok(appliedJobs);
         } catch (Exception e) {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                     .body("Error fetching applied jobs: " + e.getMessage());
         }
     }
    
}