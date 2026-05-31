package com.notification.engine.service;

public interface EmailService {

    void sendEmail(
            String to,
            String subject,
            String message
    );
}