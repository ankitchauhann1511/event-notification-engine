package com.notification.engine.kafka.consumer;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.notification.engine.dto.TemplateNotificationEvent;
import com.notification.engine.entity.DeliveryLog;
import com.notification.engine.entity.Notification;
import com.notification.engine.entity.NotificationPreference;
import com.notification.engine.entity.NotificationTemplate;
import com.notification.engine.repository.DeliveryLogRepository;
import com.notification.engine.repository.NotificationPreferenceRepository;
import com.notification.engine.repository.NotificationRepository;
import com.notification.engine.repository.NotificationTemplateRepository;
import com.notification.engine.service.EmailService;
import com.notification.engine.service.PushNotificationService;
import com.notification.engine.service.SmsService;
import com.notification.engine.service.TemplateEngineService;
import com.notification.engine.service.WhatsAppService;
import com.notification.engine.util.QuietHoursUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final EmailService emailService;

    private final SmsService smsService;

    private final WhatsAppService whatsAppService;

    private final PushNotificationService pushNotificationService;

    private final NotificationRepository notificationRepository;

    private final NotificationPreferenceRepository preferenceRepository;

    private final NotificationTemplateRepository templateRepository;

    private final TemplateEngineService templateEngineService;

    private final DeliveryLogRepository deliveryLogRepository;

    @KafkaListener(
            topics = "payment-events",
            groupId = "notification-group"
    )
    public void consume(
            TemplateNotificationEvent event) {

        try {

            log.info(
                    "Received Event From Kafka: {}",
                    event
            );

            /*
             * QUIET HOURS CHECK
             */

            if (QuietHoursUtil.isQuietHours()) {

                log.warn(
                        "Notification Blocked Due To Quiet Hours"
                );

                return;
            }

            /*
             * USER PREFERENCE CHECK
             */

            NotificationPreference preference =
                    preferenceRepository
                            .findByUserId(
                                    event.getUserId()
                            )
                            .orElse(null);

            if (preference == null) {

                log.warn(
                        "No Notification Preference Found"
                );

                return;
            }

            /*
             * FETCH TEMPLATE
             */

            NotificationTemplate template =
                    templateRepository
                            .findByTemplateName(
                                    event.getTemplateName()
                            )
                            .orElse(null);

            if (template == null) {

                log.warn(
                        "Template Not Found"
                );

                return;
            }

            /*
             * GENERATE DYNAMIC MESSAGE
             */

            String finalMessage =
                    templateEngineService.processTemplate(
                            template.getBody(),
                            event.getVariables()
                    );

            /*
             * SEND NOTIFICATION
             */

            switch (
                    event.getChannel().toUpperCase()
            ) {

                case "EMAIL":

                    if (preference.isEmailEnabled()) {

                        emailService.sendEmail(
                                "test@gmail.com",
                                template.getSubject(),
                                finalMessage
                        );

                        log.info(
                                "EMAIL Sent Successfully"
                        );
                    }

                    break;

                case "SMS":

                    if (preference.isSmsEnabled()) {

                        smsService.sendSms(
                                "9876543210",
                                finalMessage
                        );

                        log.info(
                                "SMS Sent Successfully"
                        );
                    }

                    break;

                case "WHATSAPP":

                    if (preference.isWhatsappEnabled()) {

                        whatsAppService
                                .sendWhatsAppMessage(
                                        "9876543210",
                                        finalMessage
                                );

                        log.info(
                                "WHATSAPP Sent Successfully"
                        );
                    }

                    break;

                case "PUSH":

                    if (preference.isPushEnabled()) {

                        pushNotificationService
                                .sendPushNotification(
                                        event.getUserId(),
                                        finalMessage
                                );

                        log.info(
                                "PUSH Notification Sent Successfully"
                        );
                    }

                    break;

                default:

                    log.warn(
                            "Invalid Notification Channel"
                    );
            }

            /*
             * SAVE NOTIFICATION HISTORY
             */

            Notification notification =
                    new Notification();

            notification.setEventType(
                    event.getEventType()
            );

            notification.setUserId(
                    event.getUserId()
            );

            notification.setMessage(
                    finalMessage
            );

            notification.setChannel(
                    event.getChannel()
            );

            notification.setStatus(
                    "SENT"
            );

            notification.setCreatedAt(
                    LocalDateTime.now()
            );

            notificationRepository.save(
                    notification
            );

            log.info(
                    "Notification Saved Successfully"
            );

            /*
             * SAVE DELIVERY ANALYTICS
             */

            DeliveryLog deliveryLog =
                    new DeliveryLog();

            deliveryLog.setEventType(
                    event.getEventType()
            );

            deliveryLog.setChannel(
                    event.getChannel()
            );

            deliveryLog.setStatus(
                    "SUCCESS"
            );

            deliveryLog.setCreatedAt(
                    LocalDateTime.now()
            );

            deliveryLogRepository.save(
                    deliveryLog
            );

            log.info(
                    "Delivery Log Saved Successfully"
            );

        } catch (Exception ex) {

            log.error(
                    "Notification Processing Failed: {}",
                    ex.getMessage()
            );

            /*
             * SAVE FAILED DELIVERY LOG
             */

            DeliveryLog failedLog =
                    new DeliveryLog();

            failedLog.setEventType(
                    event.getEventType()
            );

            failedLog.setChannel(
                    event.getChannel()
            );

            failedLog.setStatus(
                    "FAILED"
            );

            failedLog.setCreatedAt(
                    LocalDateTime.now()
            );

            deliveryLogRepository.save(
                    failedLog
            );

            log.error(
                    "Failed Delivery Log Saved"
            );
        }
    }
}