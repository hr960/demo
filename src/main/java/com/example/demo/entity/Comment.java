package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long poiId;

    private String userName;

    private String avatar;

    private Integer rating;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String images;

    private Integer likeCount;

    private Boolean isLiked;

    private String createTime;

    @Column(columnDefinition = "TEXT")
    private String replies;
}
