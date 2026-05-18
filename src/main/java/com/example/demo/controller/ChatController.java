package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.User;
import com.example.demo.service.TripService;
import com.example.demo.service.UserService;
import com.example.demo.service.ZhipuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ZhipuService zhipuService;
    private final TripService tripService;
    private final UserService userService;

    @GetMapping("/history")
    public Result<List<ChatMessage>> getChatHistory(
            @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = resolveUserId(token);
        return Result.success(tripService.getChatHistory(userId));
    }

    @PostMapping("/send")
    public Result<Map<String, Object>> sendMessage(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody Map<String, Object> body) {
        Long userId = resolveUserId(token);
        String content = (String) body.get("content");

        ChatMessage userMsg = new ChatMessage();
        userMsg.setUserId(userId);
        userMsg.setRole("user");
        userMsg.setContent(content);
        userMsg.setTimestamp(System.currentTimeMillis());
        userMsg.setIsStreaming(false);
        tripService.saveChatMessage(userMsg);

        @SuppressWarnings("unchecked")
        List<Map<String, String>> messages = (List<Map<String, String>>) body.get("messages");
        if (messages == null) {
            messages = new ArrayList<>();
        }

        String reply = zhipuService.chat(messages);

        ChatMessage assistantMsg = new ChatMessage();
        assistantMsg.setUserId(userId);
        assistantMsg.setRole("assistant");
        assistantMsg.setContent(reply);
        assistantMsg.setTimestamp(System.currentTimeMillis());
        assistantMsg.setIsStreaming(false);
        tripService.saveChatMessage(assistantMsg);

        return Result.success(Map.of(
                "userMsg", userMsg,
                "assistantMsg", assistantMsg
        ));
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamChat(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody Map<String, Object> body) {
        Long userId = resolveUserId(token);
        String content = (String) body.get("content");

        ChatMessage userMsg = new ChatMessage();
        userMsg.setUserId(userId);
        userMsg.setRole("user");
        userMsg.setContent(content);
        userMsg.setTimestamp(System.currentTimeMillis());
        userMsg.setIsStreaming(false);
        tripService.saveChatMessage(userMsg);

        @SuppressWarnings("unchecked")
        List<Map<String, String>> messages = (List<Map<String, String>>) body.get("messages");
        if (messages == null) {
            messages = new ArrayList<>();
        }

        return zhipuService.streamChat(messages);
    }

    @DeleteMapping("/history")
    public Result<Void> clearHistory(
            @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = resolveUserId(token);
        tripService.clearChatHistory(userId);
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
