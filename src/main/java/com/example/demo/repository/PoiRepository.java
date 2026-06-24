package com.example.demo.repository;

import com.example.demo.entity.Poi;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PoiRepository extends JpaRepository<Poi, Long> {

    List<Poi> findAllByOrderByRatingDesc();

    List<Poi> findByCityOrderByRatingDesc(String city);

    List<Poi> findByIsFavoriteTrue();

    Page<Poi> findByCity(String city, Pageable pageable);

    @Query("SELECT p FROM Poi p WHERE p.city = :city AND (LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Poi> searchByCityAndKeyword(@Param("city") String city, @Param("keyword") String keyword);

    @Query("SELECT p FROM Poi p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Poi> searchByKeyword(@Param("keyword") String keyword);
}
