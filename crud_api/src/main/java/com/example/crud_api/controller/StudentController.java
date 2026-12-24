package com.example.crud_api.controller;

import com.example.crud_api.entity.Student;
import com.example.crud_api.exceptions.StudentNotFoundException;
import com.example.crud_api.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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

    @GetMapping("api/student/{id}")
    public ResponseEntity<Student> findById(@PathVariable Long id){
        Student student = studentService.findById(id);
        if(student==null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            throw new StudentNotFoundException("Student for id - " + id + " Not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

//    @ExceptionHandler(StudentNotFoundException.class)
//    public ResponseEntity<String> handledStudentNotFound(StudentNotFoundException ex){
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//    }

    @GetMapping("api/students")
    public ResponseEntity<List<Student>> findAll(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.findAll());
    }

    @GetMapping("api/student/")
    public ResponseEntity<Student> findByNameAndEmail(@RequestParam(defaultValue = "") String name, @RequestParam(defaultValue = "") String email){
        Student student = studentService.findByNameAndEmail(name,email);
        if(student==null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }


}
