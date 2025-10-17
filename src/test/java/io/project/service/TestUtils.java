package io.project.service;

import io.project.model.Employee;

import java.util.List;
import java.util.Map;

public class TestUtils {

    public static Employee EMPLOYEE_1 = new Employee(1, "John", "Doe", 123000);
    public static Employee EMPLOYEE_2 = new Employee(2, "Jane", "Dow", 3000000);
    public static Employee EMPLOYEE_3 = new Employee(3, "Sam", "Williams", 2000000);

    public static List<Employee> EMPLOYEE_LIST = List.of(
            EMPLOYEE_1,
            EMPLOYEE_2,
            EMPLOYEE_3);

    public static Map<String, Employee> EMPLOYEE_MAP = Map.of(
            "id1", EMPLOYEE_1,
            "id2", EMPLOYEE_2,
            "id3", EMPLOYEE_3);
}
