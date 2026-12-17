package com.example.CustomIdGenerator.repository;

import com.example.CustomIdGenerator.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,String> {
}
