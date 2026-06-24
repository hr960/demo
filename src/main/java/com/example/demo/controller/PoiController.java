package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Poi;
import com.example.demo.entity.Route;
import com.example.demo.entity.Trip;
import com.example.demo.service.PoiService;
import com.example.demo.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/poi")
@RequiredArgsConstructor
public class PoiController {

    private final PoiService poiService;
    private final TripService tripService;

    @GetMapping("/list")
    public Result<Map<String, Object>> getPoiList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String city) {
        Page<Poi> poiPage = poiService.getPoiList(page, size, city);
        return Result.success(Map.of(
                "list", poiPage.getContent(),
                "total", poiPage.getTotalElements()
        ));
    }

    @GetMapping("/detail/{id}")
    public Result<Poi> getPoiDetail(@PathVariable Long id) {
        Poi poi = poiService.getPoiById(id);
        if (poi == null) return Result.error(404, "景点不存在");
        return Result.success(poi);
    }

    @GetMapping("/hot")
    public Result<List<Poi>> getHotPoi(@RequestParam(defaultValue = "10") int limit,
                                        @RequestParam(required = false) String city) {
        return Result.success(poiService.getHotPoiList(limit, city));
    }

    @GetMapping("/search")
    public Result<List<Poi>> searchPoi(@RequestParam(defaultValue = "") String keyword,
                                        @RequestParam(required = false) String city) {
        return Result.success(poiService.searchPoi(keyword, city));
    }

    @GetMapping("/rating")
    public Result<List<Poi>> getRatingPoi(@RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "20") int size,
                                           @RequestParam(required = false) String city) {
        return Result.success(poiService.getRatingPoiList(page, size, city));
    }

    @GetMapping("/route")
    public Result<List<Route>> getRouteList(@RequestParam(required = false) String city) {
        return Result.success(poiService.getRouteList(city));
    }

    @GetMapping("/favorites")
    public Result<List<Poi>> getFavoritePois() {
        return Result.success(poiService.getFavoritePois());
    }

    @GetMapping("/my-trips")
    public Result<List<Trip>> getMyTrips(@RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = resolveUserId(token);
        return Result.success(tripService.getTripsByUserId(userId, null));
    }

    @PostMapping("/favorite/{id}")
    public Result<Poi> toggleFavorite(@PathVariable Long id) {
        Poi poi = poiService.toggleFavorite(id);
        if (poi == null) return Result.error(404, "景点不存在");
        return Result.success(poi);
    }

    private Long resolveUserId(String token) {
        if (token == null || token.isEmpty()) return 1L;
        if (token.startsWith("Bearer ")) token = token.substring(7);
        if (token.startsWith("mock_")) return 1L;
        try {
            return Long.parseLong(token);
        } catch (NumberFormatException e) {
            return 1L;
        }
    }
}
