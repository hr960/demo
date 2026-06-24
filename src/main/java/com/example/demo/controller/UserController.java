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
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final TripService tripService;

    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && token.startsWith("Bearer ")) {
            String t = token.substring(7);
            User user = userService.getUserByToken(t);
            if (user != null) return Result.success(user);
        }
        User defaultUser = userService.getUserById(1L);
        return Result.success(defaultUser);
    }

    @PostMapping("/login/phone")
    public Result<Map<String, Object>> loginByPhone(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        if (phone == null || phone.length() != 11) {
            return Result.error(400, "请输入正确的手机号");
        }
        User user = userService.loginByPhone(phone);
        return Result.success(Map.of(
                "token", user.getToken(),
                "userInfo", user
        ));
    }

    @PostMapping("/login/wechat")
    public Result<Map<String, Object>> loginByWechat() {
        User user = userService.loginByWechat();
        return Result.success(Map.of(
                "token", user.getToken(),
                "userInfo", user
        ));
    }

    @PutMapping("/info")
    public Result<User> updateUserInfo(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody User updateData) {
        Long userId = 1L;
        if (token != null && token.startsWith("Bearer ")) {
            String t = token.substring(7);
            User user = userService.getUserByToken(t);
            if (user != null) userId = user.getId();
        }
        User updated = userService.updateUserInfo(userId, updateData);
        if (updated == null) return Result.error(404, "用户不存在");
        return Result.success(updated);
    }

    @GetMapping("/trips")
    public Result<List<Trip>> getTripList(@RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = 1L;
        if (token != null && token.startsWith("Bearer ")) {
            String t = token.substring(7);
            User user = userService.getUserByToken(t);
            if (user != null) userId = user.getId();
        }
        return Result.success(tripService.getTripsByUserId(userId));
    }
}
