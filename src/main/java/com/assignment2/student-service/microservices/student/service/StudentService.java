package com.microservices.student.service;

import com.microservices.student.dto.CourseDTO;
import com.microservices.student.dto.StudentResponseDTO;
import com.microservices.student.entity.Student;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Student Service Layer
 * Handles business logic and inter-service communication
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StudentService {
    
    private final RestTemplate restTemplate;
    private final Map<Long, Student> students = new HashMap<>();
    
    @Value("${course.service.url}")
    private String courseServiceUrl;
    
    public StudentService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        
        // Initialize with sample data
        students.put(1L, Student.builder()
                .studentId(1L)
                .studentName("Neha")
                .email("neha@student.com")
                .phone("9876543210")
                .enrolledCourseIds(List.of(501L, 502L)) // Multiple courses
                .build());
        
        students.put(2L, Student.builder()
                .studentId(2L)
                .studentName("Arjun")
                .email("arjun@student.com")
                .phone("9876543211")
                .enrolledCourseIds(List.of(503L))
                .build());
        
        students.put(3L, Student.builder()
                .studentId(3L)
                .studentName("Kavya")
                .email("kavya@student.com")
                .phone("9876543212")
                .enrolledCourseIds(List.of(501L, 503L, 504L)) // Multiple courses
                .build());
    }
    
    public StudentResponseDTO getStudentWithCourses(Long studentId) {
        Student student = students.get(studentId);
        
        if (student == null) {
            return null;
        }
        
        // Call Course Service to get course details for all enrolled courses
        List<CourseDTO> enrolledCourses = new ArrayList<>();
        
        for (Long courseId : student.getEnrolledCourseIds()) {
            log.info("Calling Course Service for course ID: {}", courseId);
            
            try {
                String url = courseServiceUrl + "/courses/" + courseId;
                CourseDTO course = restTemplate.getForObject(url, CourseDTO.class);
                
                if (course != null) {
                    enrolledCourses.add(course);
                    log.info("Course details fetched: {}", course.getCourseName());
                }
            } catch (Exception e) {
                log.error("Error calling Course Service for course {}: {}", courseId, e.getMessage());
            }
        }
        
        // Build response DTO
        return StudentResponseDTO.builder()
                .studentId(student.getStudentId())
                .studentName(student.getStudentName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .enrolledCourses(enrolledCourses)
                .build();
    }
}
