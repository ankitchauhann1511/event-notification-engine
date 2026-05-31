package com.notification.engine.service.impl;

import com.notification.engine.dto.NotificationEvent;
import com.notification.engine.kafka.producer.NotificationProducer;
import com.notification.engine.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationProducer notificationProducer;

    @Override
    public void sendNotification(NotificationEvent event) {

        notificationProducer.sendNotification(event);
    }
}