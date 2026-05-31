package com.notification.engine.kafka.consumer;

import com.notification.engine.dto.NotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DlqConsumer {

    @KafkaListener(
            topics = "payment-events-dlq",
            groupId = "dlq-group"
    )
    public void consumeDlq(NotificationEvent event) {

        log.error(
                "DLQ Event Received: {}",
                event
        );
    }
}