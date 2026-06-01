package com.assignment1.departmentservice.microservices.service;

import com.assignment1.departmentservice.microservices.entity.Department;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Department Service Layer
 */
@Service
public class DepartmentService {
    
    private final Map<Long, Department> departments = new HashMap<>();
    
    public DepartmentService() {
        // Initialize with sample data
        departments.put(101L, Department.builder()
                .departmentId(101L)
                .departmentName("Engineering")
                .location("Bangalore")
                .managerName("Suresh Kumar")
                .build());
        
        departments.put(102L, Department.builder()
                .departmentId(102L)
                .departmentName("Human Resources")
                .location("Mumbai")
                .managerName("Priya Sharma")
                .build());
        
        departments.put(103L, Department.builder()
                .departmentId(103L)
                .departmentName("Finance")
                .location("Delhi")
                .managerName("Rajesh Gupta")
                .build());
        
        departments.put(104L, Department.builder()
                .departmentId(104L)
                .departmentName("Marketing")
                .location("Pune")
                .managerName("Anjali Verma")
                .build());
    }
    
    public Department getDepartmentById(Long id) {
        return departments.get(id);
    }
}
