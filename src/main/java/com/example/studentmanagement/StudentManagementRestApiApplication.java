package com.example.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentManagementRestApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentManagementRestApiApplication.class, args);
	}

}

/*
StudentManagementRestApiApplication.java
----------------------------------------
Purpose:
This is the main class that bootstraps the Spring Boot application.
It starts the embedded server (like Tomcat) and initializes the
Spring context.

Breakdown:

@SpringBootApplication
- Marks this class as the entry point of the Spring Boot application.
- Combines three annotations:
  1. @Configuration: Marks the class as a source of bean definitions.
  2. @EnableAutoConfiguration: Tells Spring Boot to automatically
     configure beans based on classpath settings and dependencies.
  3. @ComponentScan: Tells Spring to scan this package and sub-packages
     for components like controllers, services, and repositories.

public static void main(String[] args)
- Standard Java main method, serves as the entry point of the application.

SpringApplication.run(StudentManagementRestApiApplication.class, args);
- Launches the Spring Boot application.
- Sets up the Spring context, initializes beans, and starts the embedded
  server so the application can handle HTTP requests.

How it fits in the app:
This class is the starting point. When you run this, your
StudentController, StudentService, and StudentRepository
become active and ready to serve API requests.
 */