package com.microservices.student.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Student Response DTO with Course Details
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {
    private Long studentId;
    private String studentName;
    private String email;
    private String phone;
    private List<CourseDTO> enrolledCourses; // Bonus: Multiple courses
}
