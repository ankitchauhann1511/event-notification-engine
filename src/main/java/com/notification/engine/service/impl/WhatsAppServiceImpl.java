package com.notification.engine.service.impl;

import org.springframework.stereotype.Service;

import com.notification.engine.service.WhatsAppService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class WhatsAppServiceImpl
        implements WhatsAppService {

    @Override
    public void sendWhatsAppMessage(
            String phoneNumber,
            String message) {

        log.info(
                "WHATSAPP Message Sent To {} : {}",
                phoneNumber,
                message
        );
    }
}