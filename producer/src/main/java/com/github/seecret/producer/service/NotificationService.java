package com.github.seecret.producer.service;

import com.github.seecret.producer.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    @Value("${app.kafka.topic}")
    private String topicName;

    private final KafkaTemplate<String, Notification> kafkaTemplate;

    public void send(Notification notification) {
        log.info("Send notification: {}", notification);
        kafkaTemplate.send(topicName, UUID.randomUUID().toString(), notification);
    }
}
