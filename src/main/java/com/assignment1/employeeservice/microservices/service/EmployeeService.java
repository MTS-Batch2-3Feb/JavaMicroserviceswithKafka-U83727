package com.assignment1.employeeservice.microservices.service;

import com.assignment1.employeeservice.microservices.dto.DepartmentDTO;
import com.assignment1.employeeservice.microservices.dto.EmployeeResponseDTO;
import com.assignment1.employeeservice.microservices.entity.Employee;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * Employee Service Layer
 * Handles business logic and inter-service communication
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {
    
    private final RestTemplate restTemplate;
    private final Map<Long, Employee> employees = new HashMap<>();
    
    @Value("${department.service.url}")
    private String departmentServiceUrl;
    
    public EmployeeService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        
        // Initialize with sample data
        employees.put(1L, Employee.builder()
                .employeeId(1L)
                .employeeName("Rahul")
                .departmentId(101L)
                .email("rahul@company.com")
                .designation("Senior Software Engineer")
                .build());
        
        employees.put(2L, Employee.builder()
                .employeeId(2L)
                .employeeName("Priya")
                .departmentId(102L)
                .email("priya@company.com")
                .designation("HR Manager")
                .build());
        
        employees.put(3L, Employee.builder()
                .employeeId(3L)
                .employeeName("Amit")
                .departmentId(103L)
                .email("amit@company.com")
                .designation("Financial Analyst")
                .build());
        
        employees.put(4L, Employee.builder()
                .employeeId(4L)
                .employeeName("Sneha")
                .departmentId(104L)
                .email("sneha@company.com")
                .designation("Marketing Executive")
                .build());
    }
    
    public EmployeeResponseDTO getEmployeeWithDepartment(Long employeeId) {
        Employee employee = employees.get(employeeId);
        
        if (employee == null) {
            return null;
        }
        
        // Call Department Service to get department details
        log.info("Calling Department Service for department ID: {}", employee.getDepartmentId());
        
        DepartmentDTO department = null;
        try {
            String url = departmentServiceUrl + "/departments/" + employee.getDepartmentId();
            department = restTemplate.getForObject(url, DepartmentDTO.class);
            log.info("Department details fetched successfully");
        } catch (Exception e) {
            log.error("Error calling Department Service: {}", e.getMessage());
        }
        
        // Build response DTO
        return EmployeeResponseDTO.builder()
                .employeeId(employee.getEmployeeId())
                .employeeName(employee.getEmployeeName())
                .email(employee.getEmail())
                .designation(employee.getDesignation())
                .departmentName(department != null ? department.getDepartmentName() : "Unknown")
                .location(department != null ? department.getLocation() : "Unknown")
                .managerName(department != null ? department.getManagerName() : "Unknown")
                .build();
    }
}
