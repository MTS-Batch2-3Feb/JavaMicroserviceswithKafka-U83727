package com.microservices.course.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Course Entity
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    private Long courseId;
    private String courseName;
    private String trainer;
    private Integer duration; // in hours
    private Double price;
}
