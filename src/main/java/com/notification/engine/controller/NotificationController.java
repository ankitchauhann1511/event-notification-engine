package com.notification.engine.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.notification.engine.dto.TemplateNotificationEvent;
import com.notification.engine.kafka.producer.NotificationProducer;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationProducer notificationProducer;

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(
            @RequestBody TemplateNotificationEvent event) {

        notificationProducer.sendNotification(event);

        return ResponseEntity.ok(
                "Notification Event Sent Successfully"
        );
    }
}