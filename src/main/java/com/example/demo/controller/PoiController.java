package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Poi;
import com.example.demo.entity.Route;
import com.example.demo.service.PoiService;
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

    @GetMapping("/list")
    public Result<Map<String, Object>> getPoiList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<Poi> poiPage = poiService.getPoiList(page, size);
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
    public Result<List<Poi>> getHotPoi(@RequestParam(defaultValue = "10") int limit) {
        return Result.success(poiService.getHotPoiList(limit));
    }

    @GetMapping("/route")
    public Result<List<Route>> getRouteList() {
        return Result.success(poiService.getRouteList());
    }

    @PostMapping("/favorite/{id}")
    public Result<Poi> toggleFavorite(@PathVariable Long id) {
        Poi poi = poiService.toggleFavorite(id);
        if (poi == null) return Result.error(404, "景点不存在");
        return Result.success(poi);
    }
}
