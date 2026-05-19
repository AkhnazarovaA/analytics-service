package com.ainura.analytics.kafka.service;

import com.ainura.analytics.kafka.dto.TransactionCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransactionCreatedConsumer {

    @KafkaListener(topics = "transactions.created", groupId = "analytics-group")
    public void consume(TransactionCreatedEvent event) {
        log.info("Received transaction event: {}", event);
    }
}
