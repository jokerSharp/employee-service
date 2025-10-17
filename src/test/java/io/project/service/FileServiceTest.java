package io.project.service;

import io.project.exception.FileLoadException;
import io.project.model.Employee;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

class FileServiceTest {

    FileService fileService = new FileService();

    @AfterAll
    static void teardown() {
        try {
            Files.deleteIfExists(Path.of("src/test/resources/test-file.csv"));
        } catch (IOException ignore) {}
    }

    @Test
    void saveEmployeesToFile_saveFile() {
        fileService.saveEmployeesToFile(TestUtils.EMPLOYEE_LIST, "src/test/resources/test-file.csv");
        Assertions.assertThat(Files.exists(Path.of("src/test/resources/test-file.csv")));
    }

    @Test
    void loadEmployeesFromFile_returnsEmployeeList_whenListIsFound() {
        List<Employee> employees = fileService.loadEmployeesFromFile("src/test/resources/valid-employee.csv");
        Assertions.assertThat(employees).hasSize(3);
        Assertions.assertThat(employees).isEqualTo(TestUtils.EMPLOYEE_LIST);
    }

    @Test
    void loadEmployeesFromFile_throwsFileLoadException_whenListIsNotFound() {
        assertThrows(FileLoadException.class, () -> fileService.loadEmployeesFromFile("src/test/resources/some-employee.csv"));
    }
}