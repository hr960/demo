package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User loginByPhone(String phone) {
        Optional<User> existing = userRepository.findByPhone(phone);
        if (existing.isPresent()) {
            User user = existing.get();
            user.setToken("token_" + System.currentTimeMillis());
            user.setIsLoggedIn(true);
            return userRepository.save(user);
        }
        User user = new User();
        user.setNickName("旅行者" + phone.substring(phone.length() - 4));
        user.setAvatar("https://picsum.photos/seed/" + phone + "/200/200");
        user.setLevel(1);
        user.setLevelText("探索等级 Lv.1");
        user.setRouteCount(0);
        user.setFavoriteCount(0);
        user.setPreferenceCount(0);
        user.setPhone(phone);
        user.setToken("token_" + System.currentTimeMillis());
        user.setIsLoggedIn(true);
        return userRepository.save(user);
    }

    public User loginByWechat() {
        User user = new User();
        user.setNickName("微信用户");
        user.setAvatar("https://picsum.photos/seed/wx" + System.currentTimeMillis() + "/200/200");
        user.setLevel(1);
        user.setLevelText("探索等级 Lv.1");
        user.setRouteCount(0);
        user.setFavoriteCount(0);
        user.setPreferenceCount(0);
        user.setPhone("");
        user.setToken("wx_token_" + System.currentTimeMillis());
        user.setIsLoggedIn(true);
        return userRepository.save(user);
    }

    public User getUserByToken(String token) {
        return userRepository.findByToken(token).orElse(null);
    }

    public User updateUserInfo(Long id, User updateData) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return null;
        if (updateData.getNickName() != null) user.setNickName(updateData.getNickName());
        if (updateData.getAvatar() != null) user.setAvatar(updateData.getAvatar());
        if (updateData.getBio() != null) user.setBio(updateData.getBio());
        return userRepository.save(user);
    }
}
