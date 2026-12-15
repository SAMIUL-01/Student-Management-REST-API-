# Assignment Report: Student Management REST API Using Spring Boot

| | |
|---|---|
| **Student Name** | Samiul Islam |
| **Student ID** | IT24011 |
| **Department** | Information and Communication Technology (ICT) |
| **University** | Mawlana Bhashani Science and Technology University (MBSTU) |
| **Course** | ICT 3107 and ICT 3108 |

---

## 1. Introduction

A REST API lets client programs communicate with a server over HTTP using standard methods such as GET, POST, PUT and DELETE, usually exchanging data in JSON format. This assignment develops a backend application, built with Spring Boot, that manages student information. The application supports five CRUD (Create, Read, Update, Delete) operations. To keep the project simple, student records are stored in a Java `ArrayList` in memory instead of a database. The API is tested with Postman.

## 2. Objectives

- Build a RESTful web service using Spring Boot and Maven.
- Implement five endpoints: add, view all, view by ID, update and delete a student.
- Store data temporarily using an `ArrayList`.
- Return suitable HTTP status codes (200, 201, 400, 404, 409) with `ResponseEntity`.
- Apply basic input validation (empty fields, invalid email, duplicate ID).
- Test every endpoint using Postman.

## 3. Technologies Used

| Technology | Use |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.5.0 | Application framework |
| Spring Web | REST controllers, embedded Tomcat server |
| Maven | Build and dependency management |
| ArrayList | In-memory data storage |
| IntelliJ IDEA | Development environment |
| Postman | API testing |

## 4. Project Structure

The project follows a simple layered structure:

```
student-management/
├── src/main/java/com/example/studentmanagement/
│   ├── StudentManagementApplication.java   (starts the application)
│   ├── model/Student.java                  (id, name, email, department, semester)
│   ├── controller/StudentController.java   (REST endpoints)
│   └── service/StudentService.java         (ArrayList storage, logic, validation)
├── src/main/resources/application.properties
├── postman/Student-Management-API.postman_collection.json
├── pom.xml
└── README.md
```

- **Model:** the `Student` class holds the five fields with getters and setters.
- **Service:** `StudentService` stores students in an `ArrayList` and performs add, find, update, delete and validation.
- **Controller:** `StudentController` receives HTTP requests, calls the service (injected through the constructor) and returns `ResponseEntity` responses.

## 5. API Endpoint Descriptions

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| POST | `/api/students` | Adds a new student from the JSON body. Rejects invalid data and duplicate IDs. | 201, 400, 409 |
| GET | `/api/students` | Returns all students (empty array if none). | 200 |
| GET | `/api/students/{id}` | Returns the student with the given ID. | 200, 404 |
| PUT | `/api/students/{id}` | Updates name, email, department and semester of an existing student. | 200, 400, 404 |
| DELETE | `/api/students/{id}` | Deletes the student with the given ID. | 200, 404 |

**Validation rules:** `name`, `email`, `department` and `semester` must not be empty; `email` must have a valid format; for POST, `id` must be a positive number and must not already exist.

**Sample request body (POST):**
```json
{
  "id": 1,
  "name": "Nusrat Jahan",
  "email": "nusrat.jahan@example.com",
  "department": "ICT",
  "semester": "3rd Semester"
}
```

## 6. Postman Testing Results

> **Note:** The screenshots below must be captured from real Postman runs of the working application and inserted by the student. No results are claimed here until the screenshots are added.

### 6.1 Add Student (POST `/api/students`), expected status 201 Created

> **[SCREENSHOT 1 PLACEHOLDER: insert the Postman screenshot of the POST request here]**

### 6.2 Get All Students (GET `/api/students`), expected status 200 OK

> **[SCREENSHOT 2 PLACEHOLDER: insert the Postman screenshot of the GET all request here]**

### 6.3 Get Student by ID (GET `/api/students/1`), expected status 200 OK

> **[SCREENSHOT 3 PLACEHOLDER: insert the Postman screenshot of the GET by ID request here]**

### 6.4 Update Student (PUT `/api/students/1`), expected status 200 OK

> **[SCREENSHOT 4 PLACEHOLDER: insert the Postman screenshot of the PUT request here]**

### 6.5 Delete Student (DELETE `/api/students/1`), expected status 200 OK

> **[SCREENSHOT 5 PLACEHOLDER: insert the Postman screenshot of the DELETE request here]**

## 7. Conclusion

This assignment demonstrates how to build a working REST API with Spring Boot using a clean model, service and controller structure. All five CRUD operations are implemented with suitable HTTP status codes and basic validation. Using an `ArrayList` keeps the project simple, but the data is temporary and is lost when the application restarts. A database such as MySQL with Spring Data JPA would be a natural improvement for permanent storage in a future version.
