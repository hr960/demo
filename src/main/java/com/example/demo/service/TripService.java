package com.example.demo.service;

import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.Trip;
import com.example.demo.repository.ChatMessageRepository;
import com.example.demo.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TripService {

    private final TripRepository tripRepository;
    private final ChatMessageRepository chatMessageRepository;

    public List<Trip> getTripsByUserId(Long userId, String city) {
        if (city != null && !city.isEmpty()) {
            return tripRepository.findByUserIdAndCity(userId, city);
        }
        return tripRepository.findByUserId(userId);
    }

    public Trip getTripById(Long id) {
        Optional<Trip> opt = tripRepository.findById(id);
        return opt.orElse(null);
    }

    public Trip createTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    public void deleteTrip(Long id) {
        tripRepository.deleteById(id);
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
