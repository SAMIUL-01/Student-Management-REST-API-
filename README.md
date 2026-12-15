# Student Management REST API Using Spring Boot

A simple RESTful backend that manages student records with five CRUD operations. Built with Spring Boot and Maven for **ICT 3107 and ICT 3108**. Data is kept in an in-memory `ArrayList`, so no database is needed.

## Project Overview

The application exposes a REST API at `/api/students`. A client such as Postman sends JSON over HTTP, and the server adds, lists, finds, updates or deletes students. The code is split into three small layers: **model** (data), **service** (logic and storage) and **controller** (HTTP endpoints).

## Assignment Objectives

- Build a REST API with Spring Boot and Maven.
- Implement five CRUD endpoints for a `Student` (id, name, email, department, semester).
- Store data in an `ArrayList` (no database).
- Return correct HTTP status codes using `ResponseEntity`.
- Add basic input validation.
- Test every endpoint with Postman.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 (JDK 17 or 21) | Programming language |
| Spring Boot 3.5.0 | Application framework |
| Spring Web | REST controllers and embedded Tomcat |
| Maven | Build and dependency management |
| ArrayList | Temporary in-memory storage |
| Postman | API testing |
| IntelliJ IDEA | Recommended IDE |

## Features

- Add, view all, view by ID, update and delete students.
- Duplicate ID detection (`409 Conflict`).
- Validation for empty fields and invalid email format (`400 Bad Request`).
- `404 Not Found` for missing students.
- Clean JSON error messages, e.g. `{"error": "Student with ID 5 not found"}`.
- Constructor injection in the controller.

## Project Folder Structure

```
student-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentmanagement/
│   │   │   ├── StudentManagementApplication.java
│   │   │   ├── model/
│   │   │   │   └── Student.java
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   └── service/
│   │   │       └── StudentService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/example/studentmanagement/
│       ├── StudentManagementApplicationTests.java
│       └── service/StudentServiceTest.java
├── postman/
│   └── Student-Management-API.postman_collection.json
├── screenshots/            (put your 5 Postman screenshots here)
├── pom.xml
├── Assignment-Report.md
├── SUBMISSION-GUIDE.md
├── README.md
└── .gitignore
```

## Prerequisites

- **JDK 17 or 21** (check with `java -version`)
- **IntelliJ IDEA** (Community Edition is fine). It includes its own Maven.
- **Maven 3.6+** only if you want to use the `mvn` command in a terminal (check with `mvn -version`)
- **Postman** (desktop app)
- Internet connection for the first build (Maven downloads dependencies)

## Installation

```bash
git clone https://github.com/<your-username>/student-management.git
cd student-management
```

Or download the ZIP and extract it.

## Open in IntelliJ IDEA

1. Open IntelliJ IDEA and choose **File → Open**.
2. Select the `student-management` folder (the one containing `pom.xml`).
3. Click **Trust Project** if asked. IntelliJ detects Maven and downloads dependencies (see the progress bar at the bottom).
4. Make sure the project SDK is JDK 17 or 21 (**File → Project Structure → Project**).
5. Open `StudentManagementApplication.java` and click the green ▶ next to `main`.
6. The console should end with `Tomcat started on port 8080`.

## Run Using Maven

```bash
mvn clean test              # run the unit tests
mvn spring-boot:run         # start the server

# or build a jar and run it
mvn clean package
java -jar target/student-management-0.0.1-SNAPSHOT.jar
```

## Server URL

```
http://localhost:8080
```

Base path for all endpoints: `http://localhost:8080/api/students`

## API Endpoint Documentation

| Method | Endpoint | Function | Success | Errors |
|---|---|---|---|---|
| POST | `/api/students` | Add a new student | 201 Created | 400, 409 |
| GET | `/api/students` | Retrieve all students | 200 OK | - |
| GET | `/api/students/{id}` | Retrieve student by ID | 200 OK | 404 |
| PUT | `/api/students/{id}` | Update existing student | 200 OK | 400, 404 |
| DELETE | `/api/students/{id}` | Delete student by ID | 200 OK | 404 |

### Student JSON

| Field | Type | Rule |
|---|---|---|
| id | int | Required for POST, positive, must be unique |
| name | String | Required, not empty |
| email | String | Required, valid format (name@example.com) |
| department | String | Required, not empty |
| semester | String | Required, not empty |

For `PUT`, the ID comes from the URL. Any `id` in the body is ignored.

### 1. Add Student: `POST /api/students`

Request:
```json
{
  "id": 1,
  "name": "Nusrat Jahan",
  "email": "nusrat.jahan@example.com",
  "department": "ICT",
  "semester": "3rd Semester"
}
```
Response `201 Created`:
```json
{
  "id": 1,
  "name": "Nusrat Jahan",
  "email": "nusrat.jahan@example.com",
  "department": "ICT",
  "semester": "3rd Semester"
}
```
Duplicate ID, response `409 Conflict`:
```json
{ "error": "Student with ID 1 already exists" }
```
Invalid data, response `400 Bad Request`:
```json
{ "error": "Email format is invalid" }
```

### 2. Get All Students: `GET /api/students`

Response `200 OK`:
```json
[
  {
    "id": 1,
    "name": "Nusrat Jahan",
    "email": "nusrat.jahan@example.com",
    "department": "ICT",
    "semester": "3rd Semester"
  }
]
```
If no students exist, the response is `200 OK` with `[]`.

### 3. Get Student by ID: `GET /api/students/1`

Response `200 OK`: the student object (same format as above).

Not found, response `404 Not Found`:
```json
{ "error": "Student with ID 99 not found" }
```

### 4. Update Student: `PUT /api/students/1`

Request:
```json
{
  "name": "Nusrat Jahan Mim",
  "email": "nusrat.mim@example.com",
  "department": "ICT",
  "semester": "4th Semester"
}
```
Response `200 OK`:
```json
{
  "id": 1,
  "name": "Nusrat Jahan Mim",
  "email": "nusrat.mim@example.com",
  "department": "ICT",
  "semester": "4th Semester"
}
```
Unknown ID returns `404 Not Found`; invalid data returns `400 Bad Request`.

### 5. Delete Student: `DELETE /api/students/1`

Response `200 OK`:
```json
{ "message": "Student with ID 1 deleted successfully" }
```
Unknown ID returns `404 Not Found`.

## Postman Testing Instructions

1. Start the application (it must be running on port 8080).
2. Open Postman → **Import** → select `postman/Student-Management-API.postman_collection.json`.
3. Open the collection **Student Management API** and run the requests **in order 1 → 5**:
   1. Add Student (POST): expect `201`
   2. Get All Students (GET): expect `200`
   3. Get Student by ID (GET): expect `200`
   4. Update Student (PUT): expect `200`
   5. Delete Student (DELETE): expect `200`
4. Each request has a **Tests** script that checks the status code. Look at the **Test Results** tab of the response.
5. Take a screenshot of each request showing the method, URL, body, status code and response (see `SUBMISSION-GUIDE.md`).

You can also try error cases yourself: POST the same ID twice (409), GET `/api/students/99` (404), or send an empty name (400).

## Expected HTTP Status Codes

| Code | Meaning | When |
|---|---|---|
| 200 OK | Success | GET, PUT, DELETE worked |
| 201 Created | Created | POST added a student |
| 400 Bad Request | Invalid input | Empty/missing fields, bad email, malformed JSON |
| 404 Not Found | Missing student | GET, PUT or DELETE with unknown ID |
| 409 Conflict | Duplicate | POST with an ID that already exists |

## Important Note

Students are stored in an **`ArrayList` in memory**. This storage is **temporary**: all data is **reset when the application restarts**. No database is used, as allowed by the assignment.

## Conclusion

This project shows how a Spring Boot REST API can be built in a clean three-layer structure with simple in-memory storage. It covers all five CRUD operations, proper HTTP status codes and basic validation, and it can be tested easily with Postman.
