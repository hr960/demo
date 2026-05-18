package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Trip;
import com.example.demo.entity.User;
import com.example.demo.service.TripService;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trip")
@RequiredArgsConstructor
public class TripController {

    private final TripService tripService;
    private final UserService userService;

    @GetMapping("/list")
    public Result<List<Trip>> getTripList(
            @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = resolveUserId(token);
        return Result.success(tripService.getTripsByUserId(userId));
    }

    @PostMapping("/create")
    public Result<Trip> createTrip(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody Trip trip) {
        Long userId = resolveUserId(token);
        trip.setUserId(userId);
        return Result.success(tripService.createTrip(trip));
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
