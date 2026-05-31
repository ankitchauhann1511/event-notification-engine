package com.notification.engine.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.notification.engine.dto.NotificationEvent;
import com.notification.engine.dto.TemplateNotificationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendNotification(
            TemplateNotificationEvent event) {

        kafkaTemplate.send(
                "payment-events",
                event
        );

        log.info(
                "Event Published To Kafka: {}",
                event
        );
    }

	public void sendNotification(NotificationEvent event) {
		// TODO Auto-generated method stub
		
	}
}