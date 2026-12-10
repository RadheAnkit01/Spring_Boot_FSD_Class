package com.example.SpringDataJpa_10Dec.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "library")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Library {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String bookName;

    public Library(String bookName) {
        this.bookName = bookName;
    }
}
