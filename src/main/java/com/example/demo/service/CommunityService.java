package com.example.demo.service;

import com.example.demo.entity.Community;
import com.example.demo.repository.CommunityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommunityService {

    private final CommunityRepository communityRepository;

    public List<Community> getCommunityList(String tag, String city) {
        if (city != null && !city.isEmpty()) {
            if (tag != null && !tag.isEmpty() && !"推荐".equals(tag)) {
                return communityRepository.findByTagAndCity(tag, city);
            }
            return communityRepository.findByCity(city);
        }
        if (tag == null || tag.isEmpty() || "推荐".equals(tag)) {
            return communityRepository.findAll();
        }
        return communityRepository.findByTag(tag);
    }

    public List<String> getTagList() {
        return List.of("推荐", "拍照", "美食", "亲子", "文艺", "户外", "骑行", "海景");
    }
}
