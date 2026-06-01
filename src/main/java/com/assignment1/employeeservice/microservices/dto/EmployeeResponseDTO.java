package com.assignment1.employeeservice.microservices.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Employee Response DTO with Department Details
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDTO {
    private Long employeeId;
    private String employeeName;
    private String email;
    private String designation;
    private String departmentName;
    private String location;
    private String managerName; // Bonus field
}
