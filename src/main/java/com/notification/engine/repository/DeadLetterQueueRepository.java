package com.notification.engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.notification.engine.entity.DeadLetterQueue;

@Repository
public interface DeadLetterQueueRepository
        extends JpaRepository<DeadLetterQueue, Long> {

}