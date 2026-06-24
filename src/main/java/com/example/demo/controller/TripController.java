package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Trip;
import com.example.demo.entity.User;
import com.example.demo.service.TripService;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trip")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;
    private final UserService userService;

    @GetMapping("/list")
    public Result<List<Trip>> getTripList(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestParam(required = false) String city) {
        Long userId = resolveUserId(token);
        return Result.success(tripService.getTripsByUserId(userId, city));
    }

    @GetMapping("/{id}")
    public Result<Trip> getTripDetail(@PathVariable Long id) {
        Trip trip = tripService.getTripById(id);
        if (trip == null) return Result.error(404, "行程不存在");
        return Result.success(trip);
    }

    @PostMapping("/create")
    public Result<Trip> createTrip(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody Trip trip) {
        Long userId = resolveUserId(token);
        trip.setUserId(userId);
        return Result.success(tripService.createTrip(trip));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
        return Result.success();
    }

    private Long resolveUserId(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            String t = token.substring(7);
            User user = userService.getUserByToken(t);
            if (user != null) return user.getId();
        }
        return 1L;
    }
}
