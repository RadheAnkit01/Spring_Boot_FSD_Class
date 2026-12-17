package com.example.CustomJpa.repository;

import com.example.CustomJpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
//    void save(Student student);
    List<Student> findByEmail(String email);
    Optional<Student> findByPhone(Long phone);

}
