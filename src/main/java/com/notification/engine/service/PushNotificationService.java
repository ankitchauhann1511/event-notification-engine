package com.notification.engine.service;

public interface PushNotificationService {

    void sendPushNotification(
            String userId,
            String message
    );
}