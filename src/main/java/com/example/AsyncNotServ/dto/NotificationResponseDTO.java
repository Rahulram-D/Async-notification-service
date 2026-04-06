package com.example.AsyncNotServ.dto;

import com.example.AsyncNotServ.enums.NotificationStatus;

public class NotificationResponseDTO {

    private Long id;
    private NotificationStatus status;

    public NotificationResponseDTO(Long id, NotificationStatus status) {
        this.id = id;
        this.status = status;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public NotificationStatus getStatus() {
        return status;
    }
}