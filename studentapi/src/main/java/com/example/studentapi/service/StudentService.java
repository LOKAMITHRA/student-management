package com.example.studentapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import com.example.studentapi.model.StudentRequest;
import com.example.studentapi.model.StudentResponse;
import com.example.studentapi.repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository studentRepository;
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository=studentRepository;
	}
	public StudentResponse addStudent(StudentRequest request) {

	    Student student = new Student();

	    student.setName(request.getName());
	    student.setEmail(request.getEmail());
	    student.setCourse(request.getCourse());

	    Student savedStudent = studentRepository.save(student);

	    StudentResponse response = new StudentResponse(
	        savedStudent.getId(),
	        savedStudent.getName(),
	        savedStudent.getEmail(),
	        savedStudent.getCourse()
	    );

	    return response;
	}
	public List<StudentResponse> getAllStudents(){
		List<Student> students=new ArrayList<>();
		List<StudentResponse> allStudents=new ArrayList<>();
		students.addAll(studentRepository.findAll());
		for(Student student:students) {
			StudentResponse response = new StudentResponse(
			        student.getId(),
			        student.getName(),
			        student.getEmail(),
			        student.getCourse()
			    );
			allStudents.add(response);
		}
		return allStudents;
		
	}
	public StudentResponse getStudentById(Long id) {
		
		Optional<Student> student=studentRepository.findById(id);
		if(student.isPresent()) {
		StudentResponse response = new StudentResponse(
		        student.get().getId(),
		        student.get().getName(),
		        student.get().getEmail(),
		        student.get().getCourse()
		    );
		return response;}
		
		
		else
			throw new StudentNotFoundException(id);
		
	}
		
	

    public StudentResponse updateStudent(Long id,StudentRequest request) {
    	Optional<Student> student1=studentRepository.findById(id);
		if(student1.isPresent()) {
			Student students=student1.get();
			    students.setName(request.getName());
			    students.setEmail(request.getEmail());
			    students.setCourse(request.getCourse());

			    Student savedStudent = studentRepository.save(students);

			    StudentResponse response = new StudentResponse(
			        savedStudent.getId(),
			        savedStudent.getName(),
			        savedStudent.getEmail(),
			        savedStudent.getCourse()
			    );

			    return response;
		}
		else
			throw new StudentNotFoundException(id);
    	
    }
    public void deleteStudent(Long id) {
    	Optional<Student> student1=studentRepository.findById(id);
		if(student1.isPresent()) {
			studentRepository.deleteById(id);
		}
		else
			throw new StudentNotFoundException(id);
    	
    }
}
