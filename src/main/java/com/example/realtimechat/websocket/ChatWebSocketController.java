package com.example.realtimechat.websocket;

import com.example.realtimechat.dto.ChatMessageRequest;
import com.example.realtimechat.dto.ChatMessageResponse;
import com.example.realtimechat.entity.ChatMessage;
import com.example.realtimechat.service.ChatService;
import java.security.Principal;
import java.time.Instant;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatWebSocketController {

    private final ChatService chatService;

    public ChatWebSocketController(ChatService chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessageResponse sendMessage(@Payload ChatMessageRequest request, Principal principal) {
        String sender = principal != null ? principal.getName() : "system";

        ChatMessage message = new ChatMessage();
        message.setRoomId(request.getRoomId());
        message.setSenderUsername(sender);
        message.setContent(request.getContent());
        message.setMessageType("CHAT");
        message.setCreatedAt(Instant.now());

        ChatMessage saved = chatService.save(message);
        return new ChatMessageResponse(saved.getId(), saved.getRoomId(), saved.getSenderUsername(),
                saved.getContent(), saved.getMessageType(), saved.getCreatedAt());
    }

    @MessageMapping("/chat.typing")
    @SendTo("/topic/public")
    public ChatMessageResponse typing(@Payload ChatMessageRequest request, Principal principal) {
        String sender = principal != null ? principal.getName() : "system";
        return new ChatMessageResponse(null, request.getRoomId(), sender,
                sender + " is typing...", "TYPING", Instant.now());
    }
}
