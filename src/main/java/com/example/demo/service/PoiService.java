package com.example.demo.service;

import com.example.demo.entity.Poi;
import com.example.demo.entity.Route;
import com.example.demo.repository.PoiRepository;
import com.example.demo.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PoiService {

    private final PoiRepository poiRepository;
    private final RouteRepository routeRepository;

    public Page<Poi> getPoiList(int page, int size, String city) {
        if (city != null && !city.isEmpty()) {
            return poiRepository.findByCity(city, PageRequest.of(page, size));
        }
        return poiRepository.findAll(PageRequest.of(page, size));
    }

    public Poi getPoiById(Long id) {
        return poiRepository.findById(id).orElse(null);
    }

    public List<Poi> getHotPoiList(int limit, String city) {
        List<Poi> sorted;
        if (city != null && !city.isEmpty()) {
            sorted = poiRepository.findByCityOrderByRatingDesc(city);
        } else {
            sorted = poiRepository.findAllByOrderByRatingDesc();
        }
        if (limit > 0 && limit < sorted.size()) {
            return sorted.subList(0, limit);
        }
        return sorted;
    }

    public List<Poi> getRatingPoiList(int page, int size, String city) {
        if (city != null && !city.isEmpty()) {
            return poiRepository.findByCity(city, PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "rating"))).getContent();
        }
        return poiRepository.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "rating"))).getContent();
    }

    public List<Poi> searchPoi(String keyword, String city) {
        if (keyword == null || keyword.isBlank()) {
            if (city != null && !city.isEmpty()) {
                return poiRepository.findByCityOrderByRatingDesc(city);
            }
            return poiRepository.findAll();
        }
        if (city != null && !city.isEmpty()) {
            return poiRepository.searchByCityAndKeyword(city, keyword);
        }
        return poiRepository.searchByKeyword(keyword);
    }

    public Poi toggleFavorite(Long id) {
        Poi poi = poiRepository.findById(id).orElse(null);
        if (poi == null) return null;
        poi.setIsFavorite(!Boolean.TRUE.equals(poi.getIsFavorite()));
        return poiRepository.save(poi);
    }

    public List<Poi> getFavoritePois() {
        return poiRepository.findByIsFavoriteTrue();
    }

    public List<Route> getRouteList(String city) {
        if (city != null && !city.isEmpty()) {
            return routeRepository.findByCity(city);
        }
        return routeRepository.findAll();
    }
}
