//package com.example.JobPortal.controllers;
//
//import com.example.JobPortal.models.JobSeeker;
//import com.example.JobPortal.models.Recruiter;
//import com.example.JobPortal.models.Role;
//import com.example.JobPortal.models.User;
//import com.example.JobPortal.Services.JobSeekerService;
//import com.example.JobPortal.Services.RecruiterService;
//import com.example.JobPortal.Services.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/profile")
//@CrossOrigin(origins = "http://localhost:4200")
//public class ProfileController {
//
//    @Autowired
//    private UserService userService;
//
//    @Autowired
//    private RecruiterService recruiterService;
//
//    @Autowired
//    private JobSeekerService jobSeekerService;
//
//    @GetMapping
//    public ResponseEntity<?> getProfileInfo(Authentication authentication) {
//        String email = authentication.getName(); // Extracted from JWT token
//        Optional<User> userOpt = userService.findByEmail(email);
//
//        if (userOpt.isEmpty()) {
//            return ResponseEntity.badRequest().body("User not found");
//        }
//
//        User user = userOpt.get();
//        Map<String, Object> profile = new HashMap<>();
//        profile.put("id", user.getId());
//        profile.put("name", user.getName());
//        profile.put("email", user.getEmail());
//        profile.put("role", user.getRole().name()); // Enum to String
//
//        // Fetch recruiter-specific info
//        if (user.getRole() == Role.RECRUITER) {
//            Optional<Recruiter> recruiterOpt = recruiterService.findByUserEmail(user.getEmail());
//            recruiterOpt.ifPresent(recruiter -> {
//                profile.put("companyName", recruiter.getCompanyName());
//                profile.put("companyBio", recruiter.getCompanyBio());
//            });
//        }
//
//        // Fetch job seeker-specific info
//        else if (user.getRole() == Role.JOB_SEEKER) {
//            Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(user.getId());
//            jobSeekerOpt.ifPresent(jobSeeker -> {
//                profile.put("qualifications", jobSeeker.getQualifications());
//                profile.put("skills", jobSeeker.getSkills());
////                profile.put("resume", jobSeeker.getResume());
////                profile.put("phone", jobSeeker.getPhone());
////                profile.put("experienceLevel", jobSeeker.getExperienceLevel());
//            });
//        }
//
//        return ResponseEntity.ok(profile);
//    }
//}



package com.example.JobPortal.controllers;

import com.example.JobPortal.models.JobSeeker;
import com.example.JobPortal.models.Recruiter;
import com.example.JobPortal.models.Role;
import com.example.JobPortal.models.User;
import com.example.JobPortal.Services.JobSeekerService;
import com.example.JobPortal.Services.RecruiterService;
import com.example.JobPortal.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    @Autowired
    private UserService userService;

    @Autowired
    private JobSeekerService jobSeekerService;

    @Autowired
    private RecruiterService recruiterService;

    // Get current user profile based on authentication
    @GetMapping
    public ResponseEntity<?> getCurrentUserProfile() {
        try {
            // Get current authentication
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String currentUserEmail = authentication.getName();
            
            // Get user from database
            Optional<User> userOpt = userService.findByEmail(currentUserEmail);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                Map<String, Object> response = new HashMap<>();
                
                // Add basic user information
                response.put("id", user.getId());
                response.put("name", user.getName());
                response.put("email", user.getEmail());
                response.put("role", user.getRole().name());
                
                // Add role-specific information
                if (user.getRole() == Role.JOB_SEEKER) {
                    Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(user.getId());
                    if (jobSeekerOpt.isPresent()) {
                        JobSeeker jobSeeker = jobSeekerOpt.get();
                        response.put("resumeUrl", jobSeeker.getResumeUrl());
                        response.put("skills", jobSeeker.getSkills());
                        response.put("qualifications", jobSeeker.getQualifications());
                    }
                } else if (user.getRole() == Role.RECRUITER) {
                    Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(user.getId());
                    if (recruiterOpt.isPresent()) {
                        Recruiter recruiter = recruiterOpt.get();
                        response.put("companyName", recruiter.getCompanyName());
                        response.put("companyBio", recruiter.getCompanyBio());
                    }
                }
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching profile: " + e.getMessage());
        }
    }

    // Update current user profile
    @PutMapping
    public ResponseEntity<?> updateCurrentUserProfile(@RequestBody Map<String, Object> profileData) {
        try {
            // Get current authentication
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String currentUserEmail = authentication.getName();
            
            // Get user from database
            Optional<User> userOpt = userService.findByEmail(currentUserEmail);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // Update basic user information if provided
                if (profileData.containsKey("name")) {
                    user.setName((String) profileData.get("name"));
                }
                
                // Save updated user
                userService.createUser(user);
                
                // Update role-specific information
                if (user.getRole() == Role.JOB_SEEKER) {
                    Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(user.getId());
                    if (jobSeekerOpt.isPresent()) {
                        JobSeeker jobSeeker = jobSeekerOpt.get();
                        
                        if (profileData.containsKey("resumeUrl")) {
                            jobSeeker.setResumeUrl((String) profileData.get("resumeUrl"));
                        }
                        if (profileData.containsKey("skills")) {
                            jobSeeker.setSkills((String) profileData.get("skills"));
                        }
                        if (profileData.containsKey("qualifications")) {
                            jobSeeker.setQualifications((String) profileData.get("qualifications"));
                        }
                        
                        jobSeekerService.registerJobSeeker(jobSeeker);
                    }
                } else if (user.getRole() == Role.RECRUITER) {
                    Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(user.getId());
                    if (recruiterOpt.isPresent()) {
                        Recruiter recruiter = recruiterOpt.get();
                        
                        if (profileData.containsKey("companyName")) {
                            recruiter.setCompanyName((String) profileData.get("companyName"));
                        }
                        if (profileData.containsKey("companyBio")) {
                            recruiter.setCompanyBio((String) profileData.get("companyBio"));
                        }
                        
                        recruiterService.registerRecruiter(recruiter);
                    }
                }
                
                return ResponseEntity.ok("Profile updated successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error updating profile: " + e.getMessage());
        }
    }
    
    // Get a specific user's profile by ID (for admin purposes or public profiles)
    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserProfile(@PathVariable Long userId) {
        try {
            // Get user from database
            User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Map<String, Object> response = new HashMap<>();
            
            // Add basic user information
            response.put("id", user.getId());
            response.put("name", user.getName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().name());
            
            // Add role-specific information
            if (user.getRole() == Role.JOB_SEEKER) {
                Optional<JobSeeker> jobSeekerOpt = jobSeekerService.getJobSeekerById(user.getId());
                if (jobSeekerOpt.isPresent()) {
                    JobSeeker jobSeeker = jobSeekerOpt.get();
//                    response.put("resumeUrl", jobSeeker.getResumeUrl());
                    response.put("skills", jobSeeker.getSkills());
                    response.put("qualifications", jobSeeker.getQualifications());
                }
            } else if (user.getRole() == Role.RECRUITER) {
                Optional<Recruiter> recruiterOpt = recruiterService.getRecruiterById(user.getId());
                if (recruiterOpt.isPresent()) {
                    Recruiter recruiter = recruiterOpt.get();
                    response.put("companyName", recruiter.getCompanyName());
                    response.put("companyBio", recruiter.getCompanyBio());
                }
            }
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching profile: " + e.getMessage());
        }
    }
}

