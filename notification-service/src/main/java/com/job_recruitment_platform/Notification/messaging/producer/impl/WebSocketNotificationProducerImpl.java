package com.job_recruitment_platform.Notification.messaging.producer.impl;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationWebSocketDto;
import com.job_recruitment_platform.Notification.messaging.producer.WebSocketNotificationProducer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class WebSocketNotificationProducerImpl implements WebSocketNotificationProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper;

    private final String WEB_SOCKET_TOPIC = "web-socket-notification";

    @Override
    public void sendJobNotificationToWebSocket(JobNotificationWebSocketDto jobNotificationDto) {
        try {
            String msg = objectMapper.writeValueAsString(jobNotificationDto);
            kafkaTemplate.send(WEB_SOCKET_TOPIC, msg);
            log.info("Sent WebSocket notification message: {}", msg);
        } catch (JsonProcessingException e) {
            log.error("JSON serialize error: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Kafka producer error: ", e);
        }
    }

}
