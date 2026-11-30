package com.pwioi.nov30_logging_and_JPA.repository;

import com.pwioi.nov30_logging_and_JPA.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyRepo extends JpaRepository<User,Integer> {
}
