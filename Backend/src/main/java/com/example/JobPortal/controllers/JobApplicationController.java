package com.example.JobPortal.controllers;

import com.example.JobPortal.models.JobApplication;
import com.example.JobPortal.models.JobApplicationRequest;
import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.JobSeeker;
import com.example.JobPortal.Services.JobApplicationService;
import com.example.JobPortal.Services.JobService;
import com.example.JobPortal.Services.JobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "http://localhost:4200")
public class JobApplicationController {

    @Autowired
    private JobApplicationService applicationService;

    @Autowired
    private JobService jobService;

    @Autowired
    private JobSeekerService jobSeekerService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    // Apply for a job
    @PostMapping
    public ResponseEntity<?> applyForJob(
            @RequestParam("jobId") Long jobId,
            @RequestParam("jobSeekerId") Long jobSeekerId,
            @RequestParam("resume") MultipartFile resume) {
        try {
            // Validate job exists
            Optional<Job> jobOpt = jobService.getJobById(jobId);
            if (!jobOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found");
            }
            
            Job job = jobOpt.get();
            
            // Validate job seeker exists
            Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(jobSeekerId);
            if (!jobSeekerOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job seeker not found");
            }
            
            JobSeeker jobSeeker = jobSeekerOpt.get();
            
            // Check if already applied
            if (applicationService.hasAlreadyApplied(job, jobSeeker)) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("You have already applied for this job");
            }

            // Validate file type
            String contentType = resume.getContentType();
            if (contentType == null || (!contentType.equals("application/pdf") && 
                !contentType.equals("application/msword") && 
                !contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Only PDF and DOC files are allowed");
            }
            
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            
            // Generate unique filename
            String originalFilename = resume.getOriginalFilename();
            String extension = originalFilename != null ? 
                originalFilename.substring(originalFilename.lastIndexOf(".")) : ".pdf";
            String filename = UUID.randomUUID().toString() + extension;
            Path filePath = uploadPath.resolve(filename);
            
            // Save the file
            Files.copy(resume.getInputStream(), filePath);
            
            // Create and save the application
            JobApplication application = new JobApplication();
            application.setJob(job);
            application.setJobSeeker(jobSeeker);
            application.setResumeUrl("/uploads/resumes/" + filename);
            
            JobApplication savedApplication = applicationService.submitApplication(application);
            
            return ResponseEntity.ok(savedApplication);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error uploading file: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error applying for job: " + e.getMessage());
        }
    }

    // Get applications by job seeker ID
    @GetMapping("/job-seeker/{jobSeekerId}")
    public ResponseEntity<?> getJobSeekerApplications(@PathVariable Long jobSeekerId) {
        try {
            Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(jobSeekerId);
            if (!jobSeekerOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job seeker not found");
            }
            
            List<JobApplication> applications = applicationService.getApplicationsByJobSeeker(jobSeekerOpt.get());
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching applications: " + e.getMessage());
        }
    }

    // Get applications for a specific job
    @GetMapping("/job/{jobId}")
    public ResponseEntity<?> getJobApplications(@PathVariable Long jobId) {
        try {
            Optional<Job> jobOpt = jobService.getJobById(jobId);
            if (!jobOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job not found");
            }
            
            List<JobApplication> applications = applicationService.getApplicationsByJob(jobOpt.get());
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching applications: " + e.getMessage());
        }
    }

    // Update application status (for recruiters)
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            Optional<JobApplication> applicationOpt = applicationService.getApplicationById(id);
            if (!applicationOpt.isPresent()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Application not found");
            }
            
            JobApplication application = applicationOpt.get();
            JobApplication updatedApplication = applicationService.updateApplicationStatus(application, status);
            
            return ResponseEntity.ok(updatedApplication);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating application: " + e.getMessage());
        }
    }

    // Get applications by status
    @GetMapping("/status/{status}")
    public ResponseEntity<?> getApplicationsByStatus(@PathVariable String status) {
        try {
            List<JobApplication> applications = applicationService.getApplicationsByStatus(status);
            return ResponseEntity.ok(applications);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching applications: " + e.getMessage());
        }
    }

    // Get single application by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getApplicationById(@PathVariable Long id) {
        try {
            Optional<JobApplication> applicationOpt = applicationService.getApplicationById(id);
            if (applicationOpt.isPresent()) {
                return ResponseEntity.ok(applicationOpt.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Application not found");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching application: " + e.getMessage());
        }
    }

    // Get resume file
    @GetMapping("/resume/{filename:.+}")
    public ResponseEntity<?> getResume(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(filename);
            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }
            
            byte[] fileContent = Files.readAllBytes(filePath);
            String contentType = Files.probeContentType(filePath);
            
            return ResponseEntity.ok()
                    .contentType(org.springframework.http.MediaType.parseMediaType(contentType))
                    .body(fileContent);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving file: " + e.getMessage());
        }
    }
}