package com.Notification_Service.dto;

public class NotificationResponse {

    /**
     * SENT / FAILED / QUEUED
     */
    private String status;

    /**
     * Provider-specific message id
     * Example: SMTP_983423
     */
    private String messageId;

    /**
     * Optional error message (only when FAILED)
     */
    private String errorMessage;

    // Getters & Setters

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
