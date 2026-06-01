package com.assignment1.departmentservice.microservices.controller;



import com.assignment1.departmentservice.microservices.entity.Department;
import com.assignment1.departmentservice.microservices.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Department REST Controller
 */
@Slf4j
@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {
    
    private final DepartmentService departmentService;
    
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        log.info("Fetching department with ID: {}", id);
        
        Department department = departmentService.getDepartmentById(id);
        
        if (department == null) {
            log.warn("Department not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
        
        log.info("Department found: {}", department.getDepartmentName());
        return ResponseEntity.ok(department);
    }
}
