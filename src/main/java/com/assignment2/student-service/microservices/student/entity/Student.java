package com.microservices.student.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Student Entity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Long studentId;
    private String studentName;
    private String email;
    private String phone;
    private List<Long> enrolledCourseIds; // Bonus: Multiple courses
}
