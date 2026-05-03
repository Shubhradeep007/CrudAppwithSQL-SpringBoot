package com.crud.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="Users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long userid;
	
	@Column(name = "user_email", nullable = false, length = 50)
	private String userEmail;
	
	@Column(name = "user_password", nullable = false)
	private String userPassword;
	
	private String role;
	
	 @PrePersist
	    public void prePersist() {
	        if (this.role == null) {
	            this.role = "ROLE_USER";
	        }
	    }

	public User(Long userid, String userEmail, String userPassword, String role) {
		super();
		this.userid = userid;
		this.userEmail = userEmail;
		this.userPassword = userPassword;
		this.role = role;
	}
		
	public User() {
		super();
	}

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
	
	
	
}
