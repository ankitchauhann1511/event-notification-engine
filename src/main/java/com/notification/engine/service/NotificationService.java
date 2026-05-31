package com.notification.engine.service;

import com.notification.engine.dto.NotificationEvent;

public interface NotificationService {

    void sendNotification(NotificationEvent event);
}