package com.job_recruitment_platform.Notification.domain.dto;

import com.job_recruitment_platform.Notification.domain.enums.NotificationType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusDto {
    private Long userId;
    private Long jobId;
    private String message;
    private NotificationType type;
}
