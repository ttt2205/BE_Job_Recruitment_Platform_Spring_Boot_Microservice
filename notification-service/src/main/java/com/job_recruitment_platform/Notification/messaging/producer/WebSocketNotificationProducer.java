package com.job_recruitment_platform.Notification.messaging.producer;

import com.job_recruitment_platform.Notification.domain.dto.JobNotificationWebSocketDto;

public interface WebSocketNotificationProducer {
    public void sendJobNotificationToWebSocket(JobNotificationWebSocketDto jobNotificationDto);
}
