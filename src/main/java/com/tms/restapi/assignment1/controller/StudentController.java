package com.tms.restapi.assignment1.controller;

import com.tms.restapi.assignment1.entity.Student;
import com.tms.restapi.assignment1.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Student REST Controller
 * Handles all Student CRUD operations
 */
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    /**
     * POST /api/students - Add new student
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> addStudent(@RequestBody Student student) {
        Student savedStudent = studentService.addStudent(student);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Student added successfully");
        response.put("data", savedStudent);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/students - Get all students
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Students retrieved successfully");
        response.put("count", students.size());
        response.put("data", students);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/students/{id} - Get student by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        
        Map<String, Object> response = new HashMap<>();
        
        if (student.isPresent()) {
            response.put("success", true);
            response.put("message", "Student found");
            response.put("data", student.get());
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Student not found with ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PUT /api/students/{id} - Update student
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateStudent(
            @PathVariable Long id, 
            @RequestBody Student student) {
        
        Optional<Student> updatedStudent = studentService.updateStudent(id, student);
        
        Map<String, Object> response = new HashMap<>();
        
        if (updatedStudent.isPresent()) {
            response.put("success", true);
            response.put("message", "Student updated successfully");
            response.put("data", updatedStudent.get());
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Student not found with ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * DELETE /api/students/{id} - Delete student
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);
        
        Map<String, Object> response = new HashMap<>();
        
        if (deleted) {
            response.put("success", true);
            response.put("message", "Student deleted successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Student not found with ID: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/students/stats - Get student statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStudentStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", studentService.getStudentCount());
        stats.put("averageMarks", studentService.getAverageMarks());
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Statistics retrieved successfully");
        response.put("data", stats);
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/students/course/{course} - Get students by course
     */
    @GetMapping("/course/{course}")
    public ResponseEntity<Map<String, Object>> getStudentsByCourse(@PathVariable String course) {
        List<Student> students = studentService.getStudentsByCourse(course);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Students retrieved for course: " + course);
        response.put("count", students.size());
        response.put("data", students);
        
        return ResponseEntity.ok(response);
    }
}
