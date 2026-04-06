package com.example.AsyncNotServ.dto;

import com.example.AsyncNotServ.enums.NotificationType;

public class NotificationRequestDTO {

    private String recipient;
    private String message;
    private NotificationType type;

    // Getters & Setters

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }
}