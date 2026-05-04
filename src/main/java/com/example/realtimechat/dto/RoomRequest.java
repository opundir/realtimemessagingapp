package com.example.realtimechat.dto;

import jakarta.validation.constraints.NotBlank;

public class RoomRequest {
    @NotBlank
    private String roomId;

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
}
