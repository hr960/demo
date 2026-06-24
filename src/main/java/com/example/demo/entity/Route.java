package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String color;

    @Column(columnDefinition = "TEXT")
    private String pois;

    @Column(columnDefinition = "TEXT")
    private String days;

    private String city;
}
