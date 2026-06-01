package com.assignment1.employeeservice.microservices.controller;

import com.assignment1.employeeservice.microservices.dto.EmployeeResponseDTO;
import com.assignment1.employeeservice.microservices.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Employee REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        log.info("Fetching employee with ID: {}", id);
        
        EmployeeResponseDTO employee = employeeService.getEmployeeWithDepartment(id);
        
        if (employee == null) {
            log.warn("Employee not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Employee found: {}", employee.getEmployeeName());
        return ResponseEntity.ok(employee);
    }
}
