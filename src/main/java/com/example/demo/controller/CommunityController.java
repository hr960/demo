package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Community;
import com.example.demo.service.CommunityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/community")
@RequiredArgsConstructor
public class CommunityController {

    private final CommunityService communityService;

    @GetMapping("/list")
    public Result<Map<String, Object>> getCommunityList(
            @RequestParam(defaultValue = "") String tag,
            @RequestParam(required = false) String city) {
        List<Community> list = communityService.getCommunityList(tag, city);
        List<String> tags = communityService.getTagList();
        return Result.success(Map.of(
                "list", list,
                "tags", tags
        ));
    }
}
