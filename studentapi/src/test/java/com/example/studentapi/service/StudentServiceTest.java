package com.example.studentapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import com.example.studentapi.model.StudentRequest;
import com.example.studentapi.model.StudentResponse;
import com.example.studentapi.repository.StudentRepository;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    // Test adding a student
    @Test
    void addStudentTest() {

        StudentRequest request = new StudentRequest();
        request.setName("Arun");
        request.setEmail("arun@gmail.com");
        request.setCourse("Java");

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> {
                    Student student = invocation.getArgument(0);
                    student.setId(1L);
                    return student;
                });

        StudentResponse response = studentService.addStudent(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Arun", response.getName());

        verify(studentRepository).save(any(Student.class));
    }

    // Test retrieving all students
    @Test
    void getAllStudentsTest() {

        when(studentRepository.findAll())
                .thenReturn(List.of(
                        createStudent(1L, "Arun", "arun@gmail.com", "Java"),
                        createStudent(2L, "Bala", "bala@gmail.com", "Python")));

        List<StudentResponse> responses = studentService.getAllStudents();

        assertEquals(2, responses.size());
        assertEquals("Arun", responses.get(0).getName());
        assertEquals("Bala", responses.get(1).getName());
    }

    // Test retrieving an existing student
    @Test
    void getStudentByIdTest() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(
                        createStudent(1L, "Arun", "arun@gmail.com", "Java")));

        StudentResponse response = studentService.getStudentById(1L);

        assertEquals(1L, response.getId());
        assertEquals("Arun", response.getName());
    }

    // Test retrieving a non-existent student
    @Test
    void getStudentByIdNotFoundTest() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudentById(100L));
    }

    // Test updating an existing student
    @Test
    void updateStudentTest() {

        Student existingStudent =
                createStudent(1L, "Arun", "arun@gmail.com", "Java");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        StudentRequest request = new StudentRequest();
        request.setName("Arun Kumar");
        request.setEmail("arunkumar@gmail.com");
        request.setCourse("Spring Boot");

        StudentResponse response = studentService.updateStudent(1L, request);

        assertEquals("Arun Kumar", response.getName());
        assertEquals("arunkumar@gmail.com", response.getEmail());
        assertEquals("Spring Boot", response.getCourse());

        verify(studentRepository).save(existingStudent);
    }

    // Test deleting an existing student
    @Test
    void deleteStudentTest() {

        Student existingStudent =
                createStudent(1L, "Arun", "arun@gmail.com", "Java");

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(existingStudent));

        studentService.deleteStudent(1L);

        verify(studentRepository).deleteById(1L);
    }

    // Test deleting a non-existent student
    @Test
    void deleteStudentNotFoundTest() {

        when(studentRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.deleteStudent(100L));
    }

    private Student createStudent(Long id, String name, String email, String course) {

        Student student = new Student();
        student.setId(id);
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        return student;
    }
}