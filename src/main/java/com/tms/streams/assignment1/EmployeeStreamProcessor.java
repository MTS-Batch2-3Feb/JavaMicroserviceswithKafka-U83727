package com.tms.streams.assignment1;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Employee Stream Processing System
 * Demonstrates: filter(), map(), sorted(), collect(), groupingBy(), max()
 */
public class EmployeeStreamProcessor {

    private final List<Employee> employees;

    public EmployeeStreamProcessor(List<Employee> employees) {
        this.employees = employees;
    }

    /**
     * Task 1: Fetch employees with salary > 60,000
     */
    public List<Employee> getHighSalaryEmployees() {
        return employees.stream()
                .filter(emp -> emp.getSalary() > 60000)
                .collect(Collectors.toList());
    }

    /**
     * Task 2: Convert employee names to uppercase
     */
    public List<String> getEmployeeNamesInUpperCase() {
        return employees.stream()
                .map(emp -> emp.getName().toUpperCase())
                .collect(Collectors.toList());
    }

    /**
     * Task 3: Sort employees by salary descending
     */
    public List<Employee> sortEmployeesBySalaryDesc() {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Task 4: Find count of active employees
     */
    public long countActiveEmployees() {
        return employees.stream()
                .filter(Employee::getActiveStatus)
                .count();
    }

    /**
     * Task 5: Group employees department-wise
     */
    public Map<String, List<Employee>> groupEmployeesByDepartment() {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
    }

    /**
     * Task 6: Find highest salary employee
     */
    public Optional<Employee> findHighestSalaryEmployee() {
        return employees.stream()
                .max(Comparator.comparing(Employee::getSalary));
    }

    /**
     * Task 7: Find second highest salary employee
     */
    public Optional<Employee> findSecondHighestSalaryEmployee() {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst();
    }

    /**
     * Bonus: Get average salary by department
     */
    public Map<String, Double> getAverageSalaryByDepartment() {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));
    }

    /**
     * Bonus: Get department with highest average salary
     */
    public Optional<Map.Entry<String, Double>> getDepartmentWithHighestAvgSalary() {
        return getAverageSalaryByDepartment().entrySet().stream()
                .max(Map.Entry.comparingByValue());
    }

    /**
     * Bonus: Get employee count by department
     */
    public Map<String, Long> getEmployeeCountByDepartment() {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));
    }

    /**
     * Bonus: Get top N highest paid employees
     */
    public List<Employee> getTopNHighestPaidEmployees(int n) {
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Bonus: Get employees with salary in range
     */
    public List<Employee> getEmployeesInSalaryRange(double min, double max) {
        return employees.stream()
                .filter(emp -> emp.getSalary() >= min && emp.getSalary() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Bonus: Get total salary expense by department
     */
    public Map<String, Double> getTotalSalaryByDepartment() {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)
                ));
    }


    // ==================== DEMO MAIN METHOD ====================
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("ASSIGNMENT 1: Employee Stream Processing Demo");
        System.out.println("=".repeat(80));
        System.out.println();

        // Create sample employees
        List<Employee> employees = Arrays.asList(
                new Employee("Alice Johnson", "IT", 75000, true),
                new Employee("Bob Smith", "HR", 55000, true),
                new Employee("Charlie Brown", "IT", 85000, true),
                new Employee("Diana Prince", "Finance", 90000, true),
                new Employee("Eve Wilson", "IT", 72000, false),
                new Employee("Frank Miller", "HR", 58000, true),
                new Employee("Grace Lee", "Finance", 95000, true),
                new Employee("Henry Davis", "IT", 80000, true),
                new Employee("Ivy Chen", "HR", 60000, true),
                new Employee("Jack Taylor", "Finance", 88000, false)
        );

        EmployeeStreamProcessor processor = new EmployeeStreamProcessor(employees);

        // Display all employees
        System.out.println("📋 ALL EMPLOYEES:");
        System.out.println("-".repeat(80));
        employees.forEach(emp -> System.out.printf("%-20s | %-10s | $%,10.2f | %s%n",
                emp.getName(), emp.getDepartment(), emp.getSalary(),
                emp.getActiveStatus() ? "Active" : "Inactive"));
        System.out.println();

        // Task 1: High salary employees
        System.out.println("1️⃣  EMPLOYEES WITH SALARY > $60,000:");
        System.out.println("-".repeat(80));
        List<Employee> highSalary = processor.getHighSalaryEmployees();
        highSalary.forEach(emp -> System.out.printf("   %-20s | $%,10.2f%n",
                emp.getName(), emp.getSalary()));
        System.out.println("   Total: " + highSalary.size() + " employees");
        System.out.println();

        // Task 2: Names in uppercase
        System.out.println("2️⃣  EMPLOYEE NAMES IN UPPERCASE:");
        System.out.println("-".repeat(80));
        List<String> upperNames = processor.getEmployeeNamesInUpperCase();
        upperNames.forEach(name -> System.out.println("   • " + name));
        System.out.println();

        // Task 3: Sort by salary
        System.out.println("3️⃣  EMPLOYEES SORTED BY SALARY (Descending):");
        System.out.println("-".repeat(80));
        List<Employee> sorted = processor.sortEmployeesBySalaryDesc();
        sorted.forEach(emp -> System.out.printf("   %-20s | $%,10.2f%n",
                emp.getName(), emp.getSalary()));
        System.out.println();

        // Task 4: Count active employees
        System.out.println("4️⃣  ACTIVE EMPLOYEES COUNT:");
        System.out.println("-".repeat(80));
        long activeCount = processor.countActiveEmployees();
        System.out.printf("   Total Active Employees: %d%n", activeCount);
        System.out.println();

        // Task 5: Group by department
        System.out.println("5️⃣  EMPLOYEES GROUPED BY DEPARTMENT:");
        System.out.println("-".repeat(80));
        Map<String, List<Employee>> byDept = processor.groupEmployeesByDepartment();
        byDept.forEach((dept, empList) -> {
            System.out.printf("   %s (%d employees):%n", dept, empList.size());
            empList.forEach(emp -> System.out.printf("      • %-20s - $%,10.2f%n",
                    emp.getName(), emp.getSalary()));
        });
        System.out.println();

        // Task 6: Highest salary employee
        System.out.println("6️⃣  HIGHEST SALARY EMPLOYEE:");
        System.out.println("-".repeat(80));
        processor.findHighestSalaryEmployee().ifPresent(emp ->
                System.out.printf("   %s | %s | $%,10.2f%n",
                        emp.getName(), emp.getDepartment(), emp.getSalary()));
        System.out.println();

        // Task 7: Second highest salary
        System.out.println("7️⃣  SECOND HIGHEST SALARY EMPLOYEE:");
        System.out.println("-".repeat(80));
        processor.findSecondHighestSalaryEmployee().ifPresent(emp ->
                System.out.printf("   %s | %s | $%,10.2f%n",
                        emp.getName(), emp.getDepartment(), emp.getSalary()));
        System.out.println();

        // Bonus: Average salary by department
        System.out.println("📊 AVERAGE SALARY BY DEPARTMENT:");
        System.out.println("-".repeat(80));
        Map<String, Double> avgSalary = processor.getAverageSalaryByDepartment();
        avgSalary.forEach((dept, avg) ->
                System.out.printf("   %-10s: $%,10.2f%n", dept, avg));
        System.out.println();

        System.out.println("=".repeat(80));
        System.out.println("✅ Assignment 1 Demo Completed!");
        System.out.println("=".repeat(80));
    }
}
