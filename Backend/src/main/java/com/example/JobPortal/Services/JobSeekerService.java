//package com.example.JobPortal.Services;
//
//import com.example.JobPortal.models.JobSeeker;
//import com.example.JobPortal.repositories.JobSeekerRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class JobSeekerService {
//	
//    @Autowired
//    private JobSeekerRepository jobSeekerRepository;
//
//    public JobSeeker registerJobSeeker(JobSeeker jobSeeker) {
//        return jobSeekerRepository.save(jobSeeker);
//    }
//
//    public Optional<JobSeeker> getJobSeekerById(Long id) {
//        return jobSeekerRepository.findById(id);
//    }
//}

//
//package com.example.JobPortal.Services;
//
//import com.example.JobPortal.models.JobSeeker;
//import com.example.JobPortal.repositories.JobSeekerRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class JobSeekerService {
//	
//    @Autowired
//    private JobSeekerRepository jobSeekerRepository;
//
//    public JobSeeker registerJobSeeker(JobSeeker jobSeeker) {
//        return jobSeekerRepository.save(jobSeeker);
//    }
//
//    public Optional<JobSeeker> getJobSeekerById(Long id) {
//        return jobSeekerRepository.findById(id);
//    }
//    
//    public JobSeeker updateJobSeeker(JobSeeker jobSeeker) {
//        return jobSeekerRepository.save(jobSeeker);
//    }
//}


package com.example.JobPortal.Services;

import com.example.JobPortal.models.JobSeeker;
import com.example.JobPortal.repositories.JobSeekerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class JobSeekerService {
	
    @Autowired
    private JobSeekerRepository jobSeekerRepository;

    public JobSeeker registerJobSeeker(JobSeeker jobSeeker) {
        return jobSeekerRepository.save(jobSeeker);
    }

    public Optional<JobSeeker> getJobSeekerById(Long id) {
        return jobSeekerRepository.findById(id);
    }
    
    public JobSeeker updateJobSeeker(JobSeeker jobSeeker) {
        return jobSeekerRepository.save(jobSeeker);
    }
}