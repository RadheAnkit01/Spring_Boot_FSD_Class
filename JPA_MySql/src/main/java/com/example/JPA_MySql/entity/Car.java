package com.example.JPA_MySql.entity;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "car")
@Getter
@Setter
@ToString
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String model;
    private String number;
    private String color;
    private String owner;

    public Car() {
    }

    public Car(String name, String model, String number, String color, String owner) {
        this.name = name;
        this.model = model;
        this.number = number;
        this.color = color;
        this.owner = owner;
    }
}
