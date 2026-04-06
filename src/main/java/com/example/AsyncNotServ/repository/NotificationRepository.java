package com.example.AsyncNotServ.repository;

import com.example.AsyncNotServ.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}
