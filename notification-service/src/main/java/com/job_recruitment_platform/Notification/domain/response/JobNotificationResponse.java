package com.job_recruitment_platform.Notification.domain.response;

import java.time.LocalDateTime;

import com.job_recruitment_platform.Notification.domain.enums.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobNotificationResponse {
    private Long id;

    private String message;

    private NotificationType type;

    private Boolean isRead;

    private LocalDateTime createdAt;
}