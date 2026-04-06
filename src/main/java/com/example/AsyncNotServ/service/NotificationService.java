package com.example.AsyncNotServ.service;

import com.example.AsyncNotServ.dto.NotificationRequestDTO;
import com.example.AsyncNotServ.dto.NotificationResponseDTO;

public interface NotificationService {

    NotificationResponseDTO sendNotification(NotificationRequestDTO requestDTO);

    NotificationResponseDTO getNotificationStatus(Long id);
}