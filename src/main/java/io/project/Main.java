package io.project;

import io.project.model.Employee;
import io.project.service.EmployeeService;
import io.project.service.FileService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Scanner;

@Slf4j
public class Main {
    public static void main(String[] args) {
        System.out.println("""
                Welcome to employee-service application
                Here is the list of available commands:
                1. load (loads employees from csv file)
                2. find_by_id (search employee by id)
                3. filter_by_salary (shows a list of employee having salary greater than input number)
                4. get_map (shows a list of employee as a dictionary)
                5. save (saves a list of employee to the the specified place)
                6. exit (exit from program)
                """);

        List<Employee> employees = List.of();
        EmployeeService employeeService = new EmployeeService();
        FileService fileService = new FileService();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String command = scanner.next();
            switch (command) {
                case ("load") -> {
                    System.out.println("Please specify the file destination");
                    employees = fileService.loadEmployeesFromFile(scanner.next());
                    System.out.println("The file is loaded");
                }
                case ("find_by_id") -> {
                    System.out.println("Please specify the id of the employee");
                    int id = -1;
                    try {
                        id = Integer.parseInt(scanner.next());
                    } catch (NumberFormatException e) {
                        log.error("Please input a number value under 2,147,483,647");
                    }
                    System.out.println(employeeService.getEmployeeById(id, employees));
                }
                case ("filter_by_salary") -> {
                    System.out.println("Please specify the salary");
                    int salary = -1;
                    try {
                        salary = Integer.parseInt(scanner.next());
                    } catch (NumberFormatException e) {
                        log.error("Please input a number value under 2,147,483,647");
                    }
                    System.out.println(employeeService.getEmployeesBySalaryGreaterThan(salary, employees));
                }
                case ("get_map") -> System.out.println(employeeService.getEmployeeMap(employees));
                case ("save") -> {
                    System.out.println("Please specify the file destination");
                    String destination = scanner.next();
                    fileService.saveEmployeesToFile(employees, destination);
                    System.out.println("The list is saved");
                }
                case ("exit") -> System.exit(0);
                default -> System.out.println("Please input the correct command");
            }
        }
    }
}