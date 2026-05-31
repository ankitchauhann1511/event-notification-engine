package com.notification.engine.service;

public interface WhatsAppService {

    void sendWhatsAppMessage(
            String phoneNumber,
            String message
    );
}