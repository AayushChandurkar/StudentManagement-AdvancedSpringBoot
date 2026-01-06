package com.example.studentmanagement.repository;

import com.example.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
/*
StudentRepository.java
---------------------
Purpose:
This interface is responsible for data access. It acts as a bridge between
the Student entity and the database. By extending JpaRepository, it automatically
provides CRUD operations without needing manual implementation.

Breakdown:

@Repository
- Marks this interface as a Spring bean for the persistence layer.
- Handles exceptions and transactions automatically (optional but good practice).

public interface StudentRepository
- Declares an interface. Spring Data JPA creates the implementation at runtime.

extends JpaRepository<Student, Long>
- Provides predefined methods for database operations like:
  - save(S entity)       : Save or update an entity
  - findById(ID id)      : Fetch entity by primary key
  - findAll()            : Fetch all entities
  - deleteById(ID id)    : Delete entity by primary key
  - existsById(ID id)    : Check if entity exists
  - count()              : Count total entities
- <Student, Long> specifies the entity type and the type of its primary key.

Custom Queries:
You can define custom finder methods, e.g.:
  List<Student> findByName(String name);
  Student findByEmail(String email);
Spring Data JPA generates the SQL automatically based on the method name.

How it fits in the app:
    Controller -> Service -> Repository -> Database
    Example: controller calls service.addStudent(student), service calls
    repository.save(student), repository saves it to the DB.
 */