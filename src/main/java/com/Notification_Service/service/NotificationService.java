package com.Notification_Service.service;

import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;

public interface NotificationService {

    /**
     * Sends a notification based on template and variables
     */
    NotificationResponse send(NotificationRequest request);
}
