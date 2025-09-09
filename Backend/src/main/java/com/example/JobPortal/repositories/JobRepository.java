package com.example.JobPortal.repositories;

import com.example.JobPortal.models.Job;
import com.example.JobPortal.models.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    // Find all active jobs
    List<Job> findByActiveTrue();
    
    // Find jobs by recruiter
    List<Job> findByRecruiter(Recruiter recruiter);
    
    // Find jobs by location
    List<Job> findByLocationContainingIgnoreCase(String location);
    
    // Find jobs by job type
    List<Job> findByJobType(String jobType);
    
    // Find jobs by skills (using LIKE query)
    @Query("SELECT j FROM Job j WHERE j.skills LIKE %:skill%")
    List<Job> findBySkillsContaining(@Param("skill") String skill);
    
    // Find jobs by title or description (using LIKE query)
    @Query("SELECT j FROM Job j WHERE j.title LIKE %:keyword% OR j.description LIKE %:keyword%")
    List<Job> searchJobs(@Param("keyword") String keyword);
}