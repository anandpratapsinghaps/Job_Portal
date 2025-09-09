package com.example.JobPortal.models;

import jakarta.persistence.*;

@Entity
@Table(name = "recruiters")
public class Recruiter {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String companyName;
    private String companyBio;

    public Recruiter() {
		// TODO Auto-generated constructor stub
	}
    
    
    
    public Recruiter(Long id, User user, String companyName, String companyBio) {
		super();
		this.id = id;
		this.user = user;
		this.companyName = companyName;
		this.companyBio = companyBio;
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

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyBio() {
        return companyBio;
    }

    public void setCompanyBio(String companyBio) {
        this.companyBio = companyBio;
    }
}