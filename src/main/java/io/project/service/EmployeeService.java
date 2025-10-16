package io.project.service;

import io.project.exception.EmployeeNotFoundException;
import io.project.model.Employee;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeService {

    public Employee getEmployeeById(int id, List<Employee> employees) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException("employee with id=%d is not found".formatted(id)));
    }

    public List<Employee> getEmployeesBySalaryGreaterThan(int targetSalary, List<Employee> employees) {
        return employees.stream()
                .filter(employee -> employee.getSalary() > targetSalary)
                .toList();
    }

    public Map<String, Employee> getEmployeeMap(List<Employee> employees) {
        Map<String, Employee> employeeMap = new HashMap<>();
        for (Employee employee : employees) {
            String key = "id" + employee.getId();
            employeeMap.put(key, employee);
        }
        return employeeMap;
    }
}
