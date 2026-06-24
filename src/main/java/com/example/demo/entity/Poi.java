package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pois")
public class Poi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category;

    private Double rating;

    private Integer commentCount;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String aiSummary;

    private String openTime;

    private String ticketPrice;

    private String traffic;

    private String topRank;

    private Double latitude;

    private Double longitude;

    @Column(columnDefinition = "TEXT")
    private String images;

    private String iconType;

    private String markerColor;

    private Boolean isFavorite;

    private String city;
}
