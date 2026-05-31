package com.notification.engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notification.engine.entity.DeliveryLog;

public interface DeliveryLogRepository
        extends JpaRepository<DeliveryLog, Long> {
}