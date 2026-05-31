package com.notification.engine.service;

public interface SmsService {

    void sendSms(
            String phoneNumber,
            String message
    );
}