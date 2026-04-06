package com.example.AsyncNotServ.service.impl;

import com.example.AsyncNotServ.dto.NotificationRequestDTO;
import com.example.AsyncNotServ.dto.NotificationResponseDTO;
import com.example.AsyncNotServ.entity.Notification;
import com.example.AsyncNotServ.enums.NotificationStatus;
import com.example.AsyncNotServ.repository.NotificationRepository;
import com.example.AsyncNotServ.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository repository;

    @Autowired
    public NotificationServiceImpl(NotificationRepository repository) {
        this.repository = repository;
    }

    @Override
    public NotificationResponseDTO sendNotification(NotificationRequestDTO requestDTO) {
        Notification notification = new Notification();
        notification.setRecipient(requestDTO.getRecipient());
        notification.setMessage(requestDTO.getMessage());
        notification.setType(requestDTO.getType());
        notification.setStatus(NotificationStatus.PENDING);
        notification.setRetryCount(0);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setUpdatedAt(LocalDateTime.now());

        Notification saved = repository.save(notification);

        return new NotificationResponseDTO(saved.getId(), saved.getStatus());
    }

    @Override
    public NotificationResponseDTO getNotificationStatus(Long id) {
        Optional<Notification> optional = repository.findById(id);
        if (optional.isPresent()) {
            Notification n = optional.get();
            return new NotificationResponseDTO(n.getId(), n.getStatus());
        } else {
            throw new RuntimeException("Notification not found with id: " + id);
        }
    }
}