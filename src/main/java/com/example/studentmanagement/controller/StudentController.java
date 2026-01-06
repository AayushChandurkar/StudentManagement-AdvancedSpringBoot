package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}

/*
StudentController.java
----------------------
Purpose:
This class handles HTTP requests from the client (frontend or Postman)
and maps them to service methods. It acts as the entry point for all
student-related API operations.

Breakdown:

@RestController
- Marks this class as a Spring REST controller.
- Combines @Controller and @ResponseBody, meaning all methods return JSON.

@RequestMapping("/students")
- Base URL for all endpoints in this controller.
- All endpoints will start with /students.

@Autowired
- Injects StudentService so controller can call business logic methods.

Endpoints:

@PostMapping
- URL: /students
- Receives a Student object in the request body (@RequestBody)
- Calls service.addStudent(student) to save it in the database.
- Returns the saved Student object.

@GetMapping
- URL: /students
- Calls service.getAllStudents() to fetch all students.
- Returns a list of Student objects.

@GetMapping("/{id}")
- URL: /students/{id}
- Uses @PathVariable to get the student ID from the URL.
- Calls service.getStudentById(id) and returns the student.

@PutMapping("/{id}")
- URL: /students/{id}
- Receives updated Student data in the request body.
- Calls service.updateStudent(id, student) to update the record.
- Returns the updated Student object.

@DeleteMapping("/{id}")
- URL: /students/{id}
- Calls service.deleteStudent(id) to remove the student from the database.
- Returns a simple confirmation message.

How it fits in the app:
Client -> Controller -> Service -> Repository -> Database
Example: A POST request to /students with JSON data is handled by this
controller, which calls the service to save the student in the database.

 */