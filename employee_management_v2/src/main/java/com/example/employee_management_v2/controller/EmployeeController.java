package com.example.employee_management_v2.controller;

import com.example.employee_management_v2.entity.Employee;
import com.example.employee_management_v2.services.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/")
    public String hello(){
        return "hello-world";
    }

    @GetMapping("/employee")
    public String employee(Model model){
        model.addAttribute("employeeList",employeeService.findAllEmployees());
        return "employee";
    }

    @GetMapping("/employee/add")
    public String addEmployee(){
        return "add-employee-form";
    }

    @PostMapping("/employee/save")
    public String saveEmployee(@ModelAttribute Employee employee){
        System.out.println("from employee controller : save employee before");
        employeeService.saveEmployee(employee);
        System.out.println("from employee controller : save employee after");
        return "redirect:/employee";
    }
}
