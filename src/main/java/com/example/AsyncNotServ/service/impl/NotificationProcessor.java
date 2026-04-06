package com.example.AsyncNotServ.service.impl;

import com.example.AsyncNotServ.entity.Notification;
import com.example.AsyncNotServ.enums.NotificationStatus;
import com.example.AsyncNotServ.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class NotificationProcessor {

    private final NotificationRepository repository;
    private final int MAX_RETRIES = 3;

    @Autowired
    public NotificationProcessor(NotificationRepository repository) {
        this.repository = repository;
    }

    // Runs every 5 seconds
    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void processNotifications() {
        List<Notification> pendingNotifications = repository.findAll().stream()
                .filter(n -> n.getStatus() == NotificationStatus.PENDING || n.getStatus() == NotificationStatus.FAILED)
                .toList();

        for (Notification n : pendingNotifications) {
            try {
                n.setStatus(NotificationStatus.PROCESSING);
                n.setUpdatedAt(LocalDateTime.now());
                repository.save(n);

                // Simulate sending (replace with real email/SMS logic)
                System.out.println("Sending notification to: " + n.getRecipient() + " | Message: " + n.getMessage());

                // Simulate success
                n.setStatus(NotificationStatus.SENT);
                n.setUpdatedAt(LocalDateTime.now());
                repository.save(n);

            } catch (Exception e) {
                n.setRetryCount(n.getRetryCount() + 1);
                if (n.getRetryCount() >= MAX_RETRIES) {
                    n.setStatus(NotificationStatus.FAILED);
                } else {
                    n.setStatus(NotificationStatus.PENDING); // retry later
                }
                n.setUpdatedAt(LocalDateTime.now());
                repository.save(n);
                System.err.println("Failed to send notification to: " + n.getRecipient());
            }
        }
    }
}