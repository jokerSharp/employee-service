package io.project;

import io.project.model.Employee;
import io.project.service.EmployeeService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "John", "Doe", 123000),
                new Employee(2, "Jane", "Dow", 3000000),
                new Employee(3, "Sam", "Williams", 2000000)
        );

        EmployeeService employeeService = new EmployeeService();
        System.out.println(employeeService.getEmployeeById(2, employees));
        System.out.println(employeeService.getEmployeeMap(employees));
    }
}