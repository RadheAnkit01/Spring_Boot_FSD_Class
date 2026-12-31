package com.example.employee_management_v2.repository;

import com.example.employee_management_v2.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
