package com.Notification_Service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;
import com.Notification_Service.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Send Email Notification
     */
    @PostMapping("/email")
    public ResponseEntity<NotificationResponse> sendEmail(
            @RequestBody NotificationRequest request) {

        NotificationResponse response =
                notificationService.send(request);

        if ("FAILED".equalsIgnoreCase(response.getStatus())) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }
}

