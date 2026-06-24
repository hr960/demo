package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nickName;

    private String avatar;

    private Integer level;

    private String levelText;

    private Integer routeCount;

    private Integer favoriteCount;

    private Integer preferenceCount;

    @Column(length = 200)
    private String bio;

    private String phone;

    private String token;

    private Boolean isLoggedIn;
}
