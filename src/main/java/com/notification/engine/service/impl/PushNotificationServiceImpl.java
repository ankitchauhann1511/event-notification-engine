package com.notification.engine.service.impl;

import org.springframework.stereotype.Service;

import com.notification.engine.service.PushNotificationService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PushNotificationServiceImpl
        implements PushNotificationService {

    @Override
    public void sendPushNotification(
            String userId,
            String message) {

        log.info(
                "PUSH Notification Sent To {} : {}",
                userId,
                message
        );
    }
}