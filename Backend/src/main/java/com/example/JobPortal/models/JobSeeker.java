package com.example.JobPortal.models;

import jakarta.persistence.*;

@Entity
@Table(name = "job_seekers")
public class JobSeeker {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String resumeUrl;
    private String skills;
    private String qualifications;

 
    public JobSeeker() {
		// TODO Auto-generated constructor stub
	}
    
    public JobSeeker(Long id, User user, String resumeUrl, String skills, String qualifications) {
		super();
		this.id = id;
		this.user = user;
		this.resumeUrl = resumeUrl;
		this.skills = skills;
		this.qualifications = qualifications;
	}

	// Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getQualifications() {
        return qualifications;
    }

    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }
}