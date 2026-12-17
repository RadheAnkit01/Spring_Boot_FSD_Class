package com.example.CustomIdGenerator.entity;

import com.example.CustomIdGenerator.utility.GenerateEmployeeId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employee")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Employee {
    @Id
    @GenerateEmployeeId //my_custom_annotation
    private String id;
    private String name;
    private String email;
}
