package com.example.realtimechat.service;

import com.example.realtimechat.dto.ChatMessageResponse;
import com.example.realtimechat.entity.ChatMessage;
import com.example.realtimechat.repository.ChatMessageRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatMessageRepository chatMessageRepository;

    public ChatService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    public ChatMessage save(ChatMessage message) {
        return chatMessageRepository.save(message);
    }

    public List<ChatMessageResponse> getHistory(String roomId) {
        return chatMessageRepository.findTop100ByRoomIdOrderByCreatedAtDesc(roomId)
                .stream()
                .map(m -> new ChatMessageResponse(
                        m.getId(), m.getRoomId(), m.getSenderUsername(), m.getContent(), m.getMessageType(), m.getCreatedAt()))
                .collect(Collectors.toList());
    }
}
