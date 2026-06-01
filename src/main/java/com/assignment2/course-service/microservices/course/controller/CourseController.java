package com.microservices.course.controller;

import com.microservices.course.entity.Course;
import com.microservices.course.service.CourseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Course REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    
    private final CourseService courseService;
    
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        log.info("Fetching course with ID: {}", id);
        
        Course course = courseService.getCourseById(id);
        
        if (course == null) {
            log.warn("Course not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Course found: {}", course.getCourseName());
        return ResponseEntity.ok(course);
    }
}
