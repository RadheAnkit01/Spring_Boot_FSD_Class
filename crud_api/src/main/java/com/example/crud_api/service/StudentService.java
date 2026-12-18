package com.example.crud_api.service;

import com.example.crud_api.entity.Student;
import com.example.crud_api.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public Student create(Student student) {
        return studentRepository.save(student);
    }
}
