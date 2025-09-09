//package com.example.JobPortal.controllers;
//
//import com.example.JobPortal.security.JwtTokenProvider;
//import com.example.JobPortal.security.JwtUtil;
//import com.example.JobPortal.models.*;
//import com.example.JobPortal.repositories.JobSeekerRepository;
//import com.example.JobPortal.repositories.RecruiterRepository;
//import com.example.JobPortal.Services.RecruiterService;
//import com.example.JobPortal.Services.UserService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/auth")
////@CrossOrigin(origins = "http://localhost:4200")
//public class AuthController {
//
//	
//	
//	
//    private final JwtUtil jwtUtil;
//    private final UserService userService;
//    private final JobSeekerRepository jobSeekerRepository;
//    private final RecruiterRepository recruiterRepository;
//    private final AuthenticationManager authenticationManager;
//
//    @Autowired
//    public AuthController(JwtUtil jwtUtil, UserService userService, 
//                         JobSeekerRepository jobSeekerRepository, 
//                         RecruiterRepository recruiterRepository,
//                         AuthenticationManager authenticationManager) {
//        this.jwtUtil = jwtUtil;
//        this.userService = userService;
//        this.jobSeekerRepository = jobSeekerRepository;
//        this.recruiterRepository = recruiterRepository;
//        this.authenticationManager = authenticationManager;
//    }
//
//    @PostMapping("/register/job-seeker")
//    public ResponseEntity<?> registerJobSeeker(@RequestBody JobSeeker jobSeekerRequest) {
//        // Set role explicitly to JOB_SEEKER
//        User user = jobSeekerRequest.getUser();
//        user.setRole(Role.JOB_SEEKER); // Use the enum value directly
//        
//        User savedUser = userService.createUser(user);
//        jobSeekerRequest.setUser(savedUser);
//        JobSeeker savedJobSeeker = jobSeekerRepository.save(jobSeekerRequest);
//
//        return ResponseEntity.ok(savedJobSeeker);
//    }
//
//    @PostMapping("/register/recruiter")
//    public ResponseEntity<?> registerRecruiter(@RequestBody Recruiter recruiterRequest) {
//        // Set role explicitly to RECRUITER
//        User user = recruiterRequest.getUser();
//        user.setRole(Role.RECRUITER); // Use the enum value directly
//        
//        User savedUser = userService.createUser(user);
//        recruiterRequest.setUser(savedUser);
//        Recruiter savedRecruiter = recruiterRepository.save(recruiterRequest);
//        
//        return ResponseEntity.ok(savedRecruiter);
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User userRequest) {
//        try {
//            Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(userRequest.getEmail(), userRequest.getPasswordHash())
//            );
//            
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//            JwtTokenProvider tokenProvider;
//			String token = tokenProvider.generateToken(authentication);
//            
//            // Get user role
//            Optional<User> userOpt = userService.findByEmail(userRequest.getEmail());
//            String role = userOpt.isPresent() ? userOpt.get().getRole().name() : "";
//            
//            Map<String, Object> response = new HashMap<>();
//            response.put("token", token);
//            response.put("role", role);
//            response.put("email", userRequest.getEmail());
//            
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            return ResponseEntity.status(401).body("Invalid credentials");
//        }
//    }
//}


package com.example.JobPortal.controllers;

import com.example.JobPortal.security.JwtUtil;
import com.example.JobPortal.models.*;
import com.example.JobPortal.repositories.JobSeekerRepository;
import com.example.JobPortal.repositories.RecruiterRepository;

import com.example.JobPortal.Services.RecruiterService;
import com.example.JobPortal.Services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

	@Autowired
    private  JwtUtil jwtUtil;
	@Autowired
    private  UserService userService;
	@Autowired
    private  JobSeekerRepository jobSeekerRepository;
	@Autowired
    private  RecruiterRepository recruiterRepository;
	@Autowired
    private  AuthenticationManager authenticationManager;
	
	


    @PostMapping("/register/job-seeker")
    public ResponseEntity<?> registerJobSeeker(@RequestBody JobSeeker jobSeekerRequest) {
        // Set role explicitly to JOB_SEEKER
        User user = jobSeekerRequest.getUser();
        user.setRole(Role.JOB_SEEKER); // Use the enum value directly
        
        User savedUser = userService.createUser(user);
        jobSeekerRequest.setUser(savedUser);
        JobSeeker savedJobSeeker = jobSeekerRepository.save(jobSeekerRequest);

        return ResponseEntity.ok(savedJobSeeker);
    }
	
	

    @PostMapping("/register/recruiter")
    public ResponseEntity<?> registerRecruiter(@RequestBody Recruiter recruiterRequest) {
        // Set role explicitly to RECRUITER
        User user = recruiterRequest.getUser();
        user.setRole(Role.RECRUITER); // Use the enum value directly
        
        User savedUser = userService.createUser(user);
        recruiterRequest.setUser(savedUser);
        Recruiter savedRecruiter = recruiterRepository.save(recruiterRequest);
        
        return ResponseEntity.ok(savedRecruiter);
    }

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User userRequest) {
//        try {
//            Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(userRequest.getEmail(), userRequest.getPasswordHash())
//            );
//            
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
//            String token = jwtUtil.generateToken(userDetails);
//            
//            // Get user role
//            Optional<User> userOpt = userService.findByEmail(userRequest.getEmail());
//            String role = userOpt.isPresent() ? userOpt.get().getRole().name() : "";
//            
//            Map<String, Object> response = new HashMap<>();
//            response.put("token", token);
//            response.put("role", role);
//            response.put("email", userRequest.getEmail());
//            
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            return ResponseEntity.status(401).body("Invalid credentials");
//        }
//    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User userRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userRequest.getEmail(), userRequest.getPasswordHash())
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);
            
            // Get user role and ID
            Optional<User> userOpt = userService.findByEmail(userRequest.getEmail());
            if (!userOpt.isPresent()) {
                return ResponseEntity.status(401).body("User not found");
            }
            
            User user = userOpt.get();
            String role = user.getRole().name();
            Long userId = user.getId();
            
            // Create response with userId included
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("role", role);
            response.put("email", userRequest.getEmail());
            response.put("id", userId);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}