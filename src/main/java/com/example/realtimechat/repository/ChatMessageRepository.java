package com.example.realtimechat.repository;

import com.example.realtimechat.entity.ChatMessage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findTop100ByRoomIdOrderByCreatedAtDesc(String roomId);
}
