package com.shayancse.TestingApp.module7TestingApplication.repositories;

import com.shayancse.TestingApp.module7TestingApplication.TestContainerConfiguration;
import com.shayancse.TestingApp.module7TestingApplication.entities.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestContainerConfiguration.class)
@DataJpaTest //Ideal for testing repo methods and interaction with the database
// Forces the use of an embedded database (H2) instead of the configured production database (PostgreSQL) during testing.
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY) <-- Don't need to write as we are using @DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) //Not replacing our real database
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee employee;

    @BeforeEach
    void setUp() {
        employee = Employee.builder()
                .name("Shayan")
                .email("shayan@gmail.com")
                .salary(1000L)
                .build();
    }

    @Test
    void testFindByEmail_whenEmailIsPresent_thenReturnEmployee() {
        // Arrange , given
        employeeRepository.save(employee); //This will save the employee inside our test database

        // Act , when
        //searching the email inside the database by findByEmail method
        List<Employee> employeeList = employeeRepository.findByEmail(employee.getEmail());

        //Assert , then
        assertThat(employeeList).isNotNull();
        assertThat(employeeList).isNotEmpty();

        assertThat(employeeList.getFirst().getEmail().equals(employee.getEmail()));
    }

    @Test
    void testFindByEmail_whenEmailIsNotFound_thenReturnEmptyEmployeeList() {
        //Arrange
        String email = "notPresent12@gmail.com";

        //Act
        List<Employee> employeeList = employeeRepository.findByEmail(email);

        //Assert
        assertThat(employeeList).isNotNull(); //The repository returned a valid List object.
        assertThat(employeeList).isEmpty(); // But the List contains zero employees.
    }
}