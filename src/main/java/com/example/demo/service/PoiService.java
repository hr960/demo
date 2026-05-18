package com.example.demo.service;

import com.example.demo.entity.Poi;
import com.example.demo.entity.Route;
import com.example.demo.repository.PoiRepository;
import com.example.demo.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PoiService {

    private final PoiRepository poiRepository;
    private final RouteRepository routeRepository;

    public Page<Poi> getPoiList(int page, int size) {
        return poiRepository.findAll(PageRequest.of(page, size));
    }

    public List<Poi> getAllPoiList() {
        return poiRepository.findAll();
    }

    public Poi getPoiById(Long id) {
        return poiRepository.findById(id).orElse(null);
    }

    public List<Poi> getHotPoiList(int limit) {
        List<Poi> sorted = poiRepository.findAllByOrderByRatingDesc();
        if (limit > 0 && limit < sorted.size()) {
            return sorted.subList(0, limit);
        }
        return sorted;
    }

    public Poi toggleFavorite(Long id) {
        Poi poi = poiRepository.findById(id).orElse(null);
        if (poi == null) return null;
        poi.setIsFavorite(!Boolean.TRUE.equals(poi.getIsFavorite()));
        return poiRepository.save(poi);
    }

    public List<Route> getRouteList() {
        return routeRepository.findAll();
    }
}
