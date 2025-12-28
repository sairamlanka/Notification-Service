package com.Notification_Service.dto;


import java.util.Map;

public class NotificationRequest {

    /**
     * Recipient address
     * (email / phone / push-token depending on channel)
     */
    private String to;

    /**
     * Template identifier
     * Example: TEACHER_CREDENTIALS
     */
    private String templateCode;

    /**
     * Dynamic variables used in the template
     * Example:
     * {
     *   "teacherName": "Ravi",
     *   "username": "ABC12345",
     *   "password": "Temp@123"
     * }
     */
    private Map<String, String> variables;

    /**
     * Optional: channel type (EMAIL, SMS, etc.)
     * Default can be EMAIL
     */
    private String channel = "EMAIL";

    // Getters & Setters

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public Map<String, String> getVariables() {
        return variables;
    }

    public void setVariables(Map<String, String> variables) {
        this.variables = variables;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }
}
