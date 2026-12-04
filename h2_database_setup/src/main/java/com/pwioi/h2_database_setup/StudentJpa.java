package com.pwioi.h2_database_setup;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpa extends JpaRepository<Student,Integer> {
}
