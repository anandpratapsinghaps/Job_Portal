//package com.example.JobPortal.Services;
//
//import com.example.JobPortal.models.Recruiter;
//import com.example.JobPortal.repositories.RecruiterRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class RecruiterService {
//
//    @Autowired
//    private RecruiterRepository recruiterRepository;
//
//    public Recruiter registerRecruiter(Recruiter recruiter) {
//        return recruiterRepository.save(recruiter);
//    }
//
//    public Optional<Recruiter> getRecruiterById(Long id) {
//        return recruiterRepository.findById(id);
//    }
//}


//
//package com.example.JobPortal.Services;
//
//import com.example.JobPortal.models.Recruiter;
//import com.example.JobPortal.models.User;
//import com.example.JobPortal.repositories.RecruiterRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class RecruiterService {
//
//    @Autowired
//    private RecruiterRepository recruiterRepository;
//
//    public Recruiter registerRecruiter(Recruiter recruiter) {
//        return recruiterRepository.save(recruiter);
//    }
//
//    public Optional<Recruiter> getRecruiterById(Long id) {
//        return recruiterRepository.findById(id);
//    }
//    
//    public Optional<Recruiter> findByUserEmail(String email) {
//        return recruiterRepository.findByUserEmail(email);
//    }
//}




//
//package com.example.JobPortal.Services;
//
//import com.example.JobPortal.models.Recruiter;
//import com.example.JobPortal.models.User;
//import com.example.JobPortal.repositories.RecruiterRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Optional;
//
//@Service
//public class RecruiterService {
//
//    @Autowired
//    private RecruiterRepository recruiterRepository;
//
//    public Recruiter registerRecruiter(Recruiter recruiter) {
//        return recruiterRepository.save(recruiter);
//    }
//
//    public Optional<Recruiter> getRecruiterById(Long id) {
//        return recruiterRepository.findById(id);
//    }
//    
//    public Optional<Recruiter> findByUserEmail(String email) {
//        return recruiterRepository.findByUserEmail(email);
//    }
//    
//    public Recruiter updateRecruiter(Recruiter recruiter) {
//        return recruiterRepository.save(recruiter);
//    }
//}





package com.example.JobPortal.Services;

import com.example.JobPortal.models.Recruiter;
import com.example.JobPortal.repositories.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;

    public Recruiter registerRecruiter(Recruiter recruiter) {
        return recruiterRepository.save(recruiter);
    }

    public Optional<Recruiter> getRecruiterById(Long id) {
        return recruiterRepository.findById(id);
    }
    
    public Optional<Recruiter> findByUserEmail(String email) {
        return recruiterRepository.findByUserEmail(email);
    }
    
    public Recruiter updateRecruiter(Recruiter recruiter) {
        return recruiterRepository.save(recruiter);
    }
}