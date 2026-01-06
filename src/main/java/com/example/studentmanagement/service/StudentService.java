package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = getStudentById(id);
        if (student != null) {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}

/*
StudentService.java
------------------
Purpose:
This class contains the business logic of the application. It sits between
the Controller and Repository layers, processing data before saving or
returning it.

Breakdown:

@Service
- Marks this class as a Spring service bean.
- Allows Spring to manage it and inject it wherever needed.

@Autowired
- Automatically injects the StudentRepository dependency into the service.
- Eliminates the need for manual instantiation.

Methods:

addStudent(Student student)
- Saves a new student entity to the database using repository.save().
- Returns the saved student with the generated ID.

getAllStudents()
- Retrieves all student entities from the database using repository.findAll().

getStudentById(Long id)
- Fetches a student by its ID using repository.findById().
- Returns null if no student is found.

updateStudent(Long id, Student updatedStudent)
- Fetches the student to update.
- Updates its fields with new values.
- Saves the updated student back to the database.
- Returns null if student with given ID does not exist.

deleteStudent(Long id)
- Deletes a student by its ID using repository.deleteById().

How it fits in the app:
Controller -> Service -> Repository -> Database
Example: Controller calls service.addStudent(student), service processes
the data and calls repository.save(student) to persist it in the database.

 */