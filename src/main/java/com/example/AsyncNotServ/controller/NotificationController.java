package com.example.AsyncNotServ.controller;

import com.example.AsyncNotServ.dto.NotificationRequestDTO;
import com.example.AsyncNotServ.dto.NotificationResponseDTO;
import com.example.AsyncNotServ.enums.NotificationStatus;
import com.example.AsyncNotServ.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public NotificationResponseDTO sendNotification(@RequestBody NotificationRequestDTO requestDTO) {
        return service.sendNotification(requestDTO);
    }

    @GetMapping("/{id}")
    public NotificationResponseDTO getNotificationStatus(@PathVariable Long id) {
        return service.getNotificationStatus(id);
    }

    @GetMapping
    public List<NotificationResponseDTO> getAllNotifications(
            @RequestParam(required = false) NotificationStatus status) {
        return service.getAllNotifications(status);
    }

    @PutMapping("/{id}")
    public NotificationResponseDTO updateNotification(
            @PathVariable Long id,
            @RequestBody NotificationRequestDTO requestDTO) {
        return service.updateNotification(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(@PathVariable Long id) {
        service.deleteNotification(id);
        return "Notification deleted with id: " + id;
    }
}