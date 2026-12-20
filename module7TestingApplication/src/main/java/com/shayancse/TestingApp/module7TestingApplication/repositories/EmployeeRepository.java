package com.shayancse.TestingApp.module7TestingApplication.repositories;

import com.shayancse.TestingApp.module7TestingApplication.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    List<Employee> findByEmail(String email);
}
