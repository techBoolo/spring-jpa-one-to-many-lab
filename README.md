# Spring JPA One-to-Many Lab

This project is a Spring Boot application designed to demonstrate the implementation of a **One-to-Many** bidirectional relationship using **Spring Data JPA** and **Hibernate**.

## 🚀 Features

- **JPA One-to-Many Bidirectional Mapping**: Implementation of `Teacher` (Parent) and `Course` (Child) entities.
- **Relationship Management**: Best practices for syncing both sides of a bidirectional relationship using helper methods.
- **Soft Delete**: Uses Hibernate 6.4+ `@SoftDelete` annotation for logical deletion of records.
- **Data Transfer Objects (DTOs)**: Clean API design using DTOs for requests and responses.
- **Automated Mapping**: Utilizes **MapStruct** for efficient entity-to-DTO conversion.
- **RESTful API**: Full CRUD operations for both Teachers and Courses.

## 🛠 Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **Hibernate**
- **H2 Database** (or any SQL database)
- **Lombok**
- **MapStruct**

## 📂 Project Structure

- `com.example.spring_jpa_one_to_many_lab.teacher`: Contains segments for Teacher entity, service, repository, and controller.
- `com.example.spring_jpa_one_to_many_lab.course`: Contains segments for Course entity, service, repository, and controller.
- `dto`: Data Transfer Objects for clean API contracts.
- `mapper`: MapStruct interfaces for entity-DTO transformations.

## 🔌 API Endpoints

### Teachers
- `POST /teachers`: Create a new teacher.
- `GET /teachers`: Get all teachers.
- `GET /teachers/{id}`: Get teacher by ID.
- `PUT /teachers/{id}`: Full update of a teacher.
- `PATCH /teachers/{id}`: Partial update/Relationship management (add/remove courses).
- `DELETE /teachers/{id}`: Soft delete a teacher.

### Courses
- `POST /courses`: Create a new course.
- `GET /courses`: Get all courses (with teacher details).
- `GET /courses/{id}`: Get course by ID.
- `PATCH /courses/{id}`: Update course name or assign to a different teacher.
- `DELETE /courses/{id}`: Soft delete a course.

## 🚦 Getting Started

1. Clone the repository.
2. Ensure you have Maven installed.
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Access the H2 console at `http://localhost:8080/h2-console` (if enabled in `application.properties`).

---
Developed as a lab for mastering Spring JPA relationships.
