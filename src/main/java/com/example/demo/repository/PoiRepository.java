package com.example.demo.repository;

import com.example.demo.entity.Poi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoiRepository extends JpaRepository<Poi, Long> {

    List<Poi> findAllByOrderByRatingDesc();
}
