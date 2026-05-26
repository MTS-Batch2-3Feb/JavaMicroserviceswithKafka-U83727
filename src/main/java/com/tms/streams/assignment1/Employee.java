package com.tms.streams.assignment1;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Assignment 1: Employee Stream Processing System
 * Real-world use case: HRMS, Payroll, Dashboard APIs
 */
@Data
@Builder
@AllArgsConstructor
public class Employee {
    private Long id;
    private String name;
    private String department;
    private Double salary;
    private Boolean activeStatus;

    public Employee(String bob_smith, String hr, int i, boolean b) {
    }
}
