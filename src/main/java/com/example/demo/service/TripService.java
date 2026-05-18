package com.example.demo.service;

import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.Trip;
import com.example.demo.repository.ChatMessageRepository;
import com.example.demo.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TripService {

    private final TripRepository tripRepository;
    private final ChatMessageRepository chatMessageRepository;

    public List<Trip> getTripsByUserId(Long userId) {
        return tripRepository.findByUserId(userId);
    }

    public Trip createTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    public List<ChatMessage> getChatHistory(Long userId) {
        return chatMessageRepository.findByUserIdOrderByTimestampAsc(userId);
    }

    public ChatMessage saveChatMessage(ChatMessage message) {
        return chatMessageRepository.save(message);
    }

    @Transactional
    public void clearChatHistory(Long userId) {
        chatMessageRepository.deleteByUserId(userId);
    }
}
