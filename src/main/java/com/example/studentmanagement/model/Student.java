package com.example.studentmanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // Constructors
    public Student() {}

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
/*
1. Class Purpose

--This is your Entity class, representing a table in the database.
--In Spring Boot with JPA/Hibernate, entity classes map Java objects to database tables. Here, each instance of Student corresponds to a row in the students table.

---------------------------------------------------------------------------------------------------------------

2. Annotations

* @Entity

--Marks this class as a JPA entity.
--Hibernate will create a corresponding table for it (if not already present).

* @Table(name = "students")

--Specifies the table name in the database.
--If you skip this, Hibernate uses the class name (Student) as the table name by default.

* @Id

--Marks the primary key field.
--Every entity must have a primary key so that Hibernate can uniquely identify each row.

* @GeneratedValue(strategy = GenerationType.IDENTITY)

--Tells JPA that the database will auto-generate the ID (like MySQL AUTO_INCREMENT).
--IDENTITY strategy relies on the database to generate the ID automatically.

---------------------------------------------------------------------------------------------------------------

3. Fields
--private Long id;
--private String name;
--private String email;


id → Primary key, auto-generated.
name and email → Regular columns in the students table.
By default, JPA maps each field to a column with the same name.
If you wanted custom column names or constraints, you could use @Column(name = "custom_name", nullable = false).

---------------------------------------------------------------------------------------------------------------

4. Constructors
--public Student() {}
--public Student(String name, String email) { ... }


Default constructor (Student()) → Required by JPA/Hibernate.
Parameterized constructor → Convenient to create new objects easily (e.g., new Student("Ayush", "a@example.com")).

---------------------------------------------------------------------------------------------------------------

5. Getters and Setters
--public Long getId() { ... }
--public void setId(Long id) { ... }

Used by Spring/JPA to read and write values from the database.
JPA relies on JavaBeans convention (private fields + public getters/setters).

---------------------------------------------------------------------------------------------------------------

6. How it fits in the app

--The Entity represents data.
--Other layers interact with it like this:

    1.Repository → Directly saves/fetches Student objects from DB.
    2.Service → Business logic, works with Student objects.
    3.Controller → Exposes Student objects via REST endpoints.

---------------------------------------------------------------------------------------------------------------

Key takeaways:

--Every JPA entity needs @Entity, @Id, and a no-args constructor.
--Fields are automatically mapped to columns.
--@GeneratedValue helps auto-generate primary keys.
--Getters/setters are crucial for JPA to access the fields.
 */