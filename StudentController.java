package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST controller: receives HTTP requests on /api/students and returns JSON responses.
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor injection: Spring gives us the StudentService automatically
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST /api/students -> add a new student (201 Created)
    @PostMapping
    public ResponseEntity<?> addStudent(@RequestBody Student student) {
        String error = studentService.validateStudent(student, true);
        if (error != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody(error));
        }
        boolean added = studentService.addStudent(student);
        if (!added) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(errorBody("Student with ID " + student.getId() + " already exists"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // GET /api/students -> list all students (200 OK, empty array if none)
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // GET /api/students/{id} -> find one student (200 OK or 404 Not Found)
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable("id") int id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isEmpty()) {
            return notFound(id);
        }
        return ResponseEntity.ok(student.get());
    }

    // PUT /api/students/{id} -> update a student (200 OK, 400, or 404)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable("id") int id, @RequestBody Student student) {
        String error = studentService.validateStudent(student, false);
        if (error != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody(error));
        }
        Optional<Student> updated = studentService.updateStudent(id, student);
        if (updated.isEmpty()) {
            return notFound(id);
        }
        return ResponseEntity.ok(updated.get());
    }

    // DELETE /api/students/{id} -> delete a student (200 OK or 404 Not Found)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable("id") int id) {
        boolean deleted = studentService.deleteStudent(id);
        if (!deleted) {
            return notFound(id);
        }
        return ResponseEntity.ok(Map.of("message", "Student with ID " + id + " deleted successfully"));
    }

    // ---------- private helper methods ----------

    private ResponseEntity<?> notFound(int id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(errorBody("Student with ID " + id + " not found"));
    }

    private Map<String, String> errorBody(String message) {
        return Map.of("error", message);
    }
}
