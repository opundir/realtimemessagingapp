package com.example.realtimechat.controller;

import com.example.realtimechat.dto.ChatMessageResponse;
import com.example.realtimechat.dto.RoomRequest;
import com.example.realtimechat.service.ChatService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final ChatService chatService;

    public MessageController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/history/{roomId}")
    public ResponseEntity<List<ChatMessageResponse>> history(@PathVariable String roomId, Principal principal) {
        return ResponseEntity.ok(chatService.getHistory(roomId));
    }

    @PostMapping("/join")
    public ResponseEntity<String> joinRoom(@Valid @RequestBody RoomRequest request) {
        return ResponseEntity.ok("Joined room: " + request.getRoomId());
    }
}
