package io.project.service;

import io.project.exception.FileLoadException;
import io.project.model.Employee;
import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
public class FileService {

    public void saveEmployeesToFile(List<Employee> employees, String filename) {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filename))) {
            for (Employee employee : employees) {
                String line = String.join(",", String.valueOf(employee.getId()), employee.getFirstName(),
                        employee.getLastName(), String.valueOf(employee.getSalary()));
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            log.error(e.getMessage());
        }
    }

    public List<Employee> loadEmployeesFromFile(String filename) {
        List<Employee> employees = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filename))) {
            while (reader.ready()) {
                String line = reader.readLine();
                Optional<Employee> optionalEmployee = deserializeFromString(line);
                optionalEmployee.ifPresent(employees::add);
            }
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new FileLoadException("file=%s is not found".formatted(filename));
        }
        return employees;
    }

    private Optional<Employee> deserializeFromString(String line) {
        String[] entity = line.split(",");
        int id;
        String firstName = entity[1].trim();
        String lastName = entity[2].trim();
        int salary;

        try {
            id = Integer.parseInt(entity[0].trim());
            salary = Integer.parseInt(entity[3].trim());
        } catch (NumberFormatException e) {
            log.error("there was an error while parsing numeric values for the the employee={}", e.getMessage());
            return Optional.empty();
        }

        if(firstName.isBlank() || lastName.isBlank()) {
            log.error("there was an error while parsing name for the employee with id={}", id);
            return Optional.empty();
        }

        return Optional.of(new Employee(id, firstName, lastName, salary));
    }
}
