package com.notification.engine.service.impl;

import org.springframework.stereotype.Service;

import com.notification.engine.service.SmsService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SmsServiceImpl implements SmsService {

    @Override
    public void sendSms(
            String phoneNumber,
            String message) {

        log.info(
                "SMS Sent To {} : {}",
                phoneNumber,
                message
        );
    }
}