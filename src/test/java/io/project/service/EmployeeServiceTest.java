package io.project.service;

import io.project.exception.EmployeeNotFoundException;
import io.project.model.Employee;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;

class EmployeeServiceTest {

    EmployeeService employeeService = new EmployeeService();

    @Test
    void getEmployeeById_returnsFoundEmployee_whenEmployeeIsPresented() {
        Employee employeeById = employeeService.getEmployeeById(1, TestUtils.EMPLOYEE_LIST);
        Assertions.assertThat(employeeById).isNotNull();
    }

    @Test
    void getEmployeeById_throwsEmployeeNotFoundException_whenNoEmployeeFound() {
        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(4, TestUtils.EMPLOYEE_LIST));
    }

    @Test
    void getEmployeesBySalaryGreaterThan_returnsFilteredList_whenPredicateBelowMaxSalary() {
        List<Employee> filteredEmployees = employeeService.getEmployeesBySalaryGreaterThan(2000000, TestUtils.EMPLOYEE_LIST);
        Assertions.assertThat(filteredEmployees).hasSize(1);
    }

    @Test
    void getEmployeesBySalaryGreaterThan_returnsEmptyList_whenPredicateAboveCurrentSalaries() {
        List<Employee> filteredEmployees = employeeService.getEmployeesBySalaryGreaterThan(4000000, TestUtils.EMPLOYEE_LIST);
        Assertions.assertThat(filteredEmployees).isEmpty();
    }

    @Test
    void getEmployeeMap() {
        Map<String, Employee> employeeMap = employeeService.getEmployeeMap(TestUtils.EMPLOYEE_LIST);
        Assertions.assertThat(employeeMap).hasSize(3);
        Assertions.assertThat(employeeMap).isEqualTo(TestUtils.EMPLOYEE_MAP);
    }
}