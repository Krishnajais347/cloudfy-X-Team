package com.cloudfy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@Column(name = "phone_number", unique = true)
	private String phoneNumber;

	private String password; // plaintext as requested

	public User() {
	}

	public User(String name, String phoneNumber, String password) {
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.password = password;
	}

	// getters & setters
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}