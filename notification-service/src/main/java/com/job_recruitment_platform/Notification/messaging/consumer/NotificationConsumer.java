package com.job_recruitment_platform.Notification.messaging.consumer;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.job_recruitment_platform.Notification.domain.dto.ApplicationStatusDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationWebSocketDto;
import com.job_recruitment_platform.Notification.domain.dto.UserDto;
import com.job_recruitment_platform.Notification.domain.entity.JobNotificationEntity;
import com.job_recruitment_platform.Notification.mapper.JobNotificationMapper;
import com.job_recruitment_platform.Notification.messaging.producer.WebSocketNotificationProducer;
import com.job_recruitment_platform.Notification.service.EmailService;
import com.job_recruitment_platform.Notification.service.JobNotificationService;
import com.job_recruitment_platform.Notification.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificationConsumer {

    private final ObjectMapper objectMapper;

    private final EmailService emailService;

    private final UserService userService;

    private final JobNotificationMapper jobNotificationMapper;

    private final JobNotificationService jobNotificationService;

    private final WebSocketNotificationProducer webSocketNotificationProducer;

    private final static String JOB_CREATED_TOPIC = "job-created";

    private final static String APPLICATION_STATUS_TOPIC = "job-status";

    @KafkaListener(topics = JOB_CREATED_TOPIC, groupId = "notification-web-group", containerFactory = "webNotificationListenerFactory")
    public void handleWebJobCreatedNotification(String message) {
        try {
            log.info("Received job created notification message: {}", message);
            JobNotificationDto jobNotificationDto = objectMapper.readValue(message, JobNotificationDto.class);

            // Xử lý logic gửi web tại đây
            List<UserDto> userIsCandidates = userService.getAllCandidatesFromMainService();
            log.info("Fetched {} candidates from main service", userIsCandidates.size());

            // Create notification for each candidate
            List<JobNotificationEntity> notifications = jobNotificationService
                    .createListNotificationForCandidates(userIsCandidates, jobNotificationDto);
            log.info("Created {} notifications for candidates", notifications.size());

            // Gửi notifications về main service để gửi websocket nếu cần thiết
            List<JobNotificationWebSocketDto> dtoList = notifications.stream()
                    .map(jobNotificationMapper::toJobNotificationWebSocketDto)
                    .collect(Collectors.toList());

            for (JobNotificationWebSocketDto dto : dtoList) {
                if (dto.getUserId() == null) {
                    continue;
                }
                log.info("UserId to send main service: " + dto.getUserId());
                // Gửi notification qua Kafka để WebSocket service xử lý
                webSocketNotificationProducer.sendJobNotificationToWebSocket(dto);
            }

        } catch (JsonProcessingException e) {
            log.error("JSON parse error: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Kafka listener error: ", e);
        }
    }

    @KafkaListener(topics = APPLICATION_STATUS_TOPIC, groupId = "notification-web-group", containerFactory = "webNotificationListenerFactory")
    public void handleWebJobStatusNotification(String message) {
        try {
            log.info("Received application status notification message for job: {}", message);
            ApplicationStatusDto dto = objectMapper.readValue(message, ApplicationStatusDto.class);

            // Create notification for candidate
            JobNotificationEntity entity = jobNotificationService.createApplicationStatusNotification(dto);

            // Gửi notifications về main service để gửi websocket nếu cần thiết
            JobNotificationWebSocketDto webSocketDto = jobNotificationMapper.toJobNotificationWebSocketDto(entity);

            // Gửi notification qua Kafka để WebSocket service xử lý
            webSocketNotificationProducer.sendJobNotificationToWebSocket(webSocketDto);

        } catch (JsonProcessingException e) {
            log.error("JSON parse error: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Kafka listener error: ", e);
        }
    }

    @KafkaListener(topics = APPLICATION_STATUS_TOPIC, groupId = "notification-email-group", containerFactory = "emailNotificationListenerFactory")
    public void handleEmailJobStatusNotification(String message) {
        try {
            log.info("Received application status notification message for email: {}", message);
            ApplicationStatusDto dto = objectMapper.readValue(message, ApplicationStatusDto.class);

            // Get user detail by userId
            UserDto userDto = userService.getUserDetailByUserIdFromMainService(dto.getUserId());
            log.info("User detail from main-service: {}", userDto);
            if (userDto != null) {
                emailService.sendApplicationEmail(userDto.getEmail(), dto);
                log.info("[ApplicationNotification] Email sent successfully to userId={}", dto.getUserId());
            } else {
                log.error("[ApplicationNotification] User not found for userId={}", dto.getUserId());
            }
        } catch (JsonProcessingException e) {
            log.error("[ApplicationNotification] JSON parse error: {}", e.getMessage(), e);
        } catch (Exception e) {
            log.error("[ApplicationNotification] Kafka listener error: ", e);
        }
    }
}
