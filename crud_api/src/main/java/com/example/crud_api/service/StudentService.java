package com.example.crud_api.service;

import com.example.crud_api.entity.Student;
import com.example.crud_api.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public Student findById(Long id) {
        return  studentRepository.findById(id).orElse(null);
    }

    public Student findByNameAndEmail(String name, String email) {
        return studentRepository.findByNameAndEmail(name,email).orElse(null);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

}
