package com.tms.streams;

import com.tms.streams.assignment1.Employee;
import com.tms.streams.assignment1.EmployeeStreamProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Assignment 1: Employee Stream Processing Tests")
class EmployeeStreamProcessorTest {

    private EmployeeStreamProcessor processor;
    private List<Employee> employees;

    @BeforeEach
    void setUp() {
        employees = Arrays.asList(
                Employee.builder().id(1L).name("John Doe").department("IT").salary(75000.0).activeStatus(true).build(),
                Employee.builder().id(2L).name("Jane Smith").department("HR").salary(65000.0).activeStatus(true).build(),
                Employee.builder().id(3L).name("Bob Wilson").department("IT").salary(85000.0).activeStatus(true).build(),
                Employee.builder().id(4L).name("Alice Brown").department("Finance").salary(55000.0).activeStatus(false).build(),
                Employee.builder().id(5L).name("Charlie Davis").department("IT").salary(95000.0).activeStatus(true).build(),
                Employee.builder().id(6L).name("Diana Miller").department("HR").salary(70000.0).activeStatus(true).build(),
                Employee.builder().id(7L).name("Eve Anderson").department("Finance").salary(80000.0).activeStatus(true).build(),
                Employee.builder().id(8L).name("Frank Thomas").department("IT").salary(50000.0).activeStatus(false).build()
        );
        processor = new EmployeeStreamProcessor(employees);
    }

    @Test
    @DisplayName("Should fetch employees with salary > 60,000")
    void shouldFetchHighSalaryEmployees() {
        List<Employee> result = processor.getHighSalaryEmployees();

        assertThat(result).hasSize(6);
        assertThat(result).allMatch(emp -> emp.getSalary() > 60000);
    }

    @Test
    @DisplayName("Should convert employee names to uppercase")
    void shouldConvertNamesToUpperCase() {
        List<String> result = processor.getEmployeeNamesInUpperCase();

        assertThat(result).hasSize(8);
        assertThat(result).contains("JOHN DOE", "JANE SMITH", "BOB WILSON");
        assertThat(result).allMatch(name -> name.equals(name.toUpperCase()));
    }

    @Test
    @DisplayName("Should sort employees by salary descending")
    void shouldSortEmployeesBySalaryDesc() {
        List<Employee> result = processor.sortEmployeesBySalaryDesc();

        assertThat(result).hasSize(8);
        assertThat(result.get(0).getSalary()).isEqualTo(95000.0);
        assertThat(result.get(result.size() - 1).getSalary()).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Should count active employees")
    void shouldCountActiveEmployees() {
        long count = processor.countActiveEmployees();

        assertThat(count).isEqualTo(6);
    }

    @Test
    @DisplayName("Should group employees by department")
    void shouldGroupEmployeesByDepartment() {
        Map<String, List<Employee>> result = processor.groupEmployeesByDepartment();

        assertThat(result).hasSize(3);
        assertThat(result.get("IT")).hasSize(4);
        assertThat(result.get("HR")).hasSize(2);
        assertThat(result.get("Finance")).hasSize(2);
    }

    @Test
    @DisplayName("Should find highest salary employee")
    void shouldFindHighestSalaryEmployee() {
        Optional<Employee> result = processor.findHighestSalaryEmployee();

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Charlie Davis");
        assertThat(result.get().getSalary()).isEqualTo(95000.0);
    }

    @Test
    @DisplayName("Should find second highest salary employee")
    void shouldFindSecondHighestSalaryEmployee() {
        Optional<Employee> result = processor.findSecondHighestSalaryEmployee();

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Bob Wilson");
        assertThat(result.get().getSalary()).isEqualTo(85000.0);
    }

    @Test
    @DisplayName("Should calculate average salary by department")
    void shouldCalculateAverageSalaryByDepartment() {
        Map<String, Double> result = processor.getAverageSalaryByDepartment();

        assertThat(result).hasSize(3);
        assertThat(result.get("IT")).isEqualTo(76250.0); // (75000+85000+95000+50000)/4
    }

    @Test
    @DisplayName("Should get top N highest paid employees")
    void shouldGetTopNHighestPaidEmployees() {
        List<Employee> result = processor.getTopNHighestPaidEmployees(3);

        assertThat(result).hasSize(3);
        assertThat(result.get(0).getSalary()).isEqualTo(95000.0);
        assertThat(result.get(1).getSalary()).isEqualTo(85000.0);
        assertThat(result.get(2).getSalary()).isEqualTo(80000.0);
    }
}
