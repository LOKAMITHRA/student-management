package com.example.studentapi.model;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class StudentRequest {
	@NotBlank
	private String name;
	@NotBlank
	@Email
	private String email;
	@NotBlank
	private String course;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public StudentRequest(@NotBlank String name, @NotBlank @Email String email, @NotBlank String course) {
		super();
		this.name = name;
		this.email = email;
		this.course = course;
	}
	public StudentRequest() {
		super();
	}
	

}
