//package com.example.JobPortal.repositories;
//
//import com.example.JobPortal.models.Recruiter;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
//}


package com.example.JobPortal.repositories;

import com.example.JobPortal.models.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    
    @Query("SELECT r FROM Recruiter r WHERE r.user.email = :email")
    Optional<Recruiter> findByUserEmail(@Param("email") String email);
}