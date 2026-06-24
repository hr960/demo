package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "communities")
public class Community {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String cover;

    private String userName;

    private String avatar;

    private Integer likeCount;

    private Integer commentCount;

    private String gradient;

    private String tag;

    private String city;
}
