package com.Notification_Service.serviceImpl;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.Notification_Service.dto.NotificationRequest;
import com.Notification_Service.dto.NotificationResponse;
import com.Notification_Service.service.NotificationService;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailNotificationServiceImpl implements NotificationService {

    private static final Logger log =
            LoggerFactory.getLogger(EmailNotificationServiceImpl.class);

    private final JavaMailSender mailSender;

    public EmailNotificationServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public NotificationResponse send(NotificationRequest request) {

        NotificationResponse response = new NotificationResponse();

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(request.getTo());
            helper.setSubject(resolveSubject(request.getTemplateCode()));

            String body = loadAndRenderTemplate(
                    request.getTemplateCode(),
                    request.getVariables()
            );

            helper.setText(body, true);
            mailSender.send(message);

            response.setStatus("SENT");
            response.setMessageId("EMAIL_" + UUID.randomUUID());

            log.info("Email sent successfully to {}", request.getTo());

        } catch (Exception ex) {

            log.error("Failed to send email to {}", request.getTo(), ex);

            response.setStatus("FAILED");
            response.setErrorMessage(ex.getMessage());
        }

        return response;
    }

    /**
     * Resolves email subject based on template
     */
    private String resolveSubject(String templateCode) {
        if ("TEACHER_CREDENTIALS".equals(templateCode)) {
            return "Your Teacher Account Credentials";
        }
        return "Notification";
    }

    /**
     * Loads HTML template and replaces variables
     */
    private String loadAndRenderTemplate(
            String templateCode,
            Map<String, String> variables) throws Exception {

        String templatePath = "templates/EmailTemplate.html";

        ClassPathResource resource =
                new ClassPathResource(templatePath);

        String content = new String(
                resource.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );

        if (variables != null) {
            for (Map.Entry<String, String> entry : variables.entrySet()) {
                content = content.replace(
                        "{{" + entry.getKey() + "}}",
                        entry.getValue()
                );
            }
        }

        return content;
    }
}
