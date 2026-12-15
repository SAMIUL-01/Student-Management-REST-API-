package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Service layer: contains the business logic and stores students in an ArrayList.
 * NOTE: ArrayList lives in memory, so all data is lost when the application restarts.
 */
@Service
public class StudentService {

    // Simple email format check, e.g. name@example.com
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    // Temporary in-memory storage
    private final List<Student> students = new ArrayList<>();

    /**
     * Adds a new student.
     *
     * @return true if added, false if a student with the same ID already exists
     */
    public synchronized boolean addStudent(Student student) {
        if (findById(student.getId()).isPresent()) {
            return false; // duplicate ID
        }
        trimFields(student);
        students.add(student);
        return true;
    }

    /** Returns a copy of all students (an empty list if there are none). */
    public synchronized List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /** Finds a student by ID. */
    public synchronized Optional<Student> getStudentById(int id) {
        return findById(id);
    }

    /**
     * Updates all fields (except ID) of an existing student.
     *
     * @return the updated student, or empty if the ID does not exist
     */
    public synchronized Optional<Student> updateStudent(int id, Student newData) {
        Optional<Student> existing = findById(id);
        if (existing.isEmpty()) {
            return Optional.empty();
        }
        Student student = existing.get();
        student.setName(newData.getName().trim());
        student.setEmail(newData.getEmail().trim());
        student.setDepartment(newData.getDepartment().trim());
        student.setSemester(newData.getSemester().trim());
        return Optional.of(student);
    }

    /**
     * Deletes a student by ID.
     *
     * @return true if a student was deleted, false if the ID does not exist
     */
    public synchronized boolean deleteStudent(int id) {
        return students.removeIf(student -> student.getId() == id);
    }

    /**
     * Checks the student data.
     *
     * @param checkId true when the ID must also be validated (used for POST)
     * @return an error message, or null if the data is valid
     */
    public String validateStudent(Student student, boolean checkId) {
        if (student == null) {
            return "Request body is required";
        }
        if (checkId && student.getId() <= 0) {
            return "ID is required and must be a positive number";
        }
        if (isBlank(student.getName())) {
            return "Name must not be empty";
        }
        if (isBlank(student.getEmail())) {
            return "Email must not be empty";
        }
        if (!EMAIL_PATTERN.matcher(student.getEmail().trim()).matches()) {
            return "Email format is invalid";
        }
        if (isBlank(student.getDepartment())) {
            return "Department must not be empty";
        }
        if (isBlank(student.getSemester())) {
            return "Semester must not be empty";
        }
        return null; // everything is fine
    }

    // ---------- private helper methods ----------

    private Optional<Student> findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void trimFields(Student student) {
        student.setName(student.getName().trim());
        student.setEmail(student.getEmail().trim());
        student.setDepartment(student.getDepartment().trim());
        student.setSemester(student.getSemester().trim());
    }
}
