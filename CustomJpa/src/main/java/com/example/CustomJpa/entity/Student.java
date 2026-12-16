package com.example.CustomJpa.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "student_db")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String address;
    private Long phone;

}
