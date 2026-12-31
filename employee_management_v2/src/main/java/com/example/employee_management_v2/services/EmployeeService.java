package com.example.employee_management_v2.services;

import com.example.employee_management_v2.entity.Employee;
import com.example.employee_management_v2.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public List<Employee> findAllEmployees(){
        return employeeRepository.findAll();
    }

    public void saveEmployee(Employee employee) {
        System.out.println("from employee service : save employee");
        employeeRepository.save(employee);
    }
}
