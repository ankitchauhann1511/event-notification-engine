package com.notification.engine.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.w3c.dom.events.MutationEvent;

import com.notification.engine.dto.NotificationEvent;
import com.notification.engine.dto.TemplateNotificationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@SuppressWarnings("unused")
@Service
@RequiredArgsConstructor
@Slf4j
public class DlqProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendToDlq(
            TemplateNotificationEvent event) {

        kafkaTemplate.send(
                "notification-dlq",
                event
        );

        log.error(
                "Event Sent To DLQ : {}",
                event
        );
    }
}