package com.microservices.student.controller;

import com.microservices.student.dto.StudentResponseDTO;
import com.microservices.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Student REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    
    private final StudentService studentService;
    
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        log.info("Fetching student with ID: {}", id);
        
        StudentResponseDTO student = studentService.getStudentWithCourses(id);
        
        if (student == null) {
            log.warn("Student not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Student found: {}", student.getStudentName());
        return ResponseEntity.ok(student);
    }
}
