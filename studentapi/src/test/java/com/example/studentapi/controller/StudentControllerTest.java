package com.example.studentapi.controller;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    // T1: Create a student with valid data
    @Test
    void createStudentTest() throws Exception {

        String request = """
                {
                    "name": "Arun",
                    "email": "arun@gmail.com",
                    "course": "Java"
                }
                """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"))
                .andExpect(jsonPath("$.course").value("Java"));
    }

    // T2: Retrieve all students
    @Test
    void getAllStudentsTest() throws Exception {

        studentRepository.save(createStudent("Arun", "arun@gmail.com", "Java"));
        studentRepository.save(createStudent("Bala", "bala@gmail.com", "Python"));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    // T3: Retrieve a student by existing ID
    @Test
    void getStudentByIdTest() throws Exception {

        Student student = studentRepository.save(
                createStudent("Arun", "arun@gmail.com", "Java"));

        mockMvc.perform(get("/students/{id}", student.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun"))
                .andExpect(jsonPath("$.email").value("arun@gmail.com"));
    }

    // T4: Update an existing student
    @Test
    void updateStudentTest() throws Exception {

        Student student = studentRepository.save(
                createStudent("Arun", "arun@gmail.com", "Java"));

        String request = """
                {
                    "name": "Arun Kumar",
                    "email": "arunkumar@gmail.com",
                    "course": "Spring Boot"
                }
                """;

        mockMvc.perform(put("/students/{id}", student.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Arun Kumar"))
                .andExpect(jsonPath("$.course").value("Spring Boot"));
    }

    // T5: Delete an existing student and check that it is no longer available
    @Test
    void deleteStudentTest() throws Exception {

        Student student = studentRepository.save(
                createStudent("Arun", "arun@gmail.com", "Java"));

        mockMvc.perform(delete("/students/{id}", student.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/students/{id}", student.getId()))
                .andExpect(status().isNotFound());
    }

    // T6: Get, update and delete a non-existent student
    @Test
    void studentNotFoundTest() throws Exception {

        Long id = 9999L;

        mockMvc.perform(get("/students/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Student with id 9999 not found"));

        String request = """
                {
                    "name": "Arun",
                    "email": "arun@gmail.com",
                    "course": "Java"
                }
                """;

        mockMvc.perform(put("/students/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/students/{id}", id))
                .andExpect(status().isNotFound());
    }

    // T7: Create a student with missing name
    @Test
    void missingNameTest() throws Exception {

        String request = """
                {
                    "name": "",
                    "email": "arun@gmail.com",
                    "course": "Java"
                }
                """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details[*].field", hasItem("name")));
    }

    // T8: Create a student with malformed email
    @Test
    void malformedEmailTest() throws Exception {

        String request = """
                {
                    "name": "Arun",
                    "email": "invalid-email",
                    "course": "Java"
                }
                """;

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(request))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.details[*].field", hasItem("email")));
    }

    private Student createStudent(String name, String email, String course) {

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        return student;
    }
}