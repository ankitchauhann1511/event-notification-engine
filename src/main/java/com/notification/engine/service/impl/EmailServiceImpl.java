package com.notification.engine.service.impl;

import org.springframework.stereotype.Service;

import com.notification.engine.service.EmailService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

    @Override
    public void sendEmail(
            String to,
            String subject,
            String message) {

        log.info(
                "EMAIL Sent To {} : {}",
                to,
                message
        );
    }
}