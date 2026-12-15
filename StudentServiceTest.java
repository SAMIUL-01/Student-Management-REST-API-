package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Simple unit tests for the ArrayList-based service (no Spring needed). */
class StudentServiceTest {

    private Student sample(int id) {
        return new Student(id, "Nusrat Jahan", "nusrat@example.com", "ICT", "3rd Semester");
    }

    @Test
    void addStudentRejectsDuplicateId() {
        StudentService service = new StudentService();
        assertTrue(service.addStudent(sample(1)));
        assertFalse(service.addStudent(sample(1)));
        assertEquals(1, service.getAllStudents().size());
    }

    @Test
    void getAllReturnsEmptyListWhenNoStudents() {
        StudentService service = new StudentService();
        assertTrue(service.getAllStudents().isEmpty());
    }

    @Test
    void updateChangesFieldsAndReturnsEmptyForMissingId() {
        StudentService service = new StudentService();
        service.addStudent(sample(1));

        Student newData = new Student(0, "Nusrat Mim", "mim@example.com", "CSE", "4th Semester");
        Student updated = service.updateStudent(1, newData).orElseThrow();
        assertEquals("Nusrat Mim", updated.getName());
        assertEquals("4th Semester", updated.getSemester());

        assertTrue(service.updateStudent(99, newData).isEmpty());
    }

    @Test
    void deleteRemovesStudentOnlyWhenIdExists() {
        StudentService service = new StudentService();
        service.addStudent(sample(1));
        assertTrue(service.deleteStudent(1));
        assertFalse(service.deleteStudent(1));
        assertTrue(service.getStudentById(1).isEmpty());
    }

    @Test
    void validationCatchesBadInput() {
        StudentService service = new StudentService();
        assertNull(service.validateStudent(sample(1), true));

        Student noName = sample(1);
        noName.setName("  ");
        assertNotNull(service.validateStudent(noName, true));

        Student badEmail = sample(1);
        badEmail.setEmail("not-an-email");
        assertNotNull(service.validateStudent(badEmail, true));

        Student noId = sample(0);
        assertNotNull(service.validateStudent(noId, true));
        assertNull(service.validateStudent(noId, false)); // ID is not checked for PUT
    }
}
