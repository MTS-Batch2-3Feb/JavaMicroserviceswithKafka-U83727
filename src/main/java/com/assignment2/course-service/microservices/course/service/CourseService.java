package com.microservices.course.service;

import com.microservices.course.entity.Course;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Course Service Layer
 */
@Service
public class CourseService {
    
    private final Map<Long, Course> courses = new HashMap<>();
    
    public CourseService() {
        // Initialize with sample data
        courses.put(501L, Course.builder()
                .courseId(501L)
                .courseName("Java Microservices")
                .trainer("Amit Sharma")
                .duration(40)
                .price(4999.0)
                .build());
        
        courses.put(502L, Course.builder()
                .courseId(502L)
                .courseName("Spring Boot Advanced")
                .trainer("Priya Reddy")
                .duration(35)
                .price(3999.0)
                .build());
        
        courses.put(503L, Course.builder()
                .courseId(503L)
                .courseName("React JS Fundamentals")
                .trainer("Rahul Verma")
                .duration(30)
                .price(2999.0)
                .build());
        
        courses.put(504L, Course.builder()
                .courseId(504L)
                .courseName("AWS Cloud Practitioner")
                .trainer("Sneha Gupta")
                .duration(25)
                .price(3499.0)
                .build());
    }
    
    public Course getCourseById(Long id) {
        return courses.get(id);
    }
}
