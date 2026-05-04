package com.example.realtimechat.dto;

import java.time.Instant;

public class ChatMessageResponse {
    private Long id;
    private String roomId;
    private String senderUsername;
    private String content;
    private String messageType;
    private Instant createdAt;

    public ChatMessageResponse() {}

    public ChatMessageResponse(Long id, String roomId, String senderUsername, String content, String messageType, Instant createdAt) {
        this.id = id;
        this.roomId = roomId;
        this.senderUsername = senderUsername;
        this.content = content;
        this.messageType = messageType;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public String getSenderUsername() { return senderUsername; }
    public void setSenderUsername(String senderUsername) { this.senderUsername = senderUsername; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
