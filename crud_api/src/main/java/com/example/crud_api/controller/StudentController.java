package com.example.crud_api.controller;

import com.example.crud_api.entity.Student;
import com.example.crud_api.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;

//    @GetMapping("/api/hello")
//    public String hello(){
//        return "Hello Student, you just hit the get api";
//    }

    @PostMapping("api/student")
    public Student create(@RequestBody Student student){
        return studentService.create(student);
    }

}
