package com.example.studentapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentapi.model.StudentRequest;
import com.example.studentapi.model.StudentResponse;
import com.example.studentapi.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	private final StudentService studentService;
	public StudentController(StudentService studentService) {
		this.studentService=studentService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public StudentResponse addStudent(@Valid @RequestBody StudentRequest request) {
		return studentService.addStudent(request);
	}
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	public List<StudentResponse> getAllStudents(){
		return studentService.getAllStudents();
	}
	@GetMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	public StudentResponse getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}
	@PutMapping("/{id}")
	@ResponseStatus(HttpStatus.OK)
	 public StudentResponse updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequest request) {
		return studentService.updateStudent(id, request);
	}
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
	}

}
