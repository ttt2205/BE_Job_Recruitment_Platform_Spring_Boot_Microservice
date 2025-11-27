package com.job_recruitment_platform.Notification.domain.dto;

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
public class JobNotificationWebSocketDto {
    private Long id;

    private Long userId;

    private String message;

    private NotificationType type;

    private Boolean isRead;

    private LocalDateTime createdAt;
}
