package com.job_recruitment_platform.Notification.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import com.job_recruitment_platform.Notification.domain.enums.NotificationType;

@Data
@Entity
@Table(name = "job_notifications")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobNotificationEntity extends BaseEntity {

    private Long userId;

    private Long jobId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationType type;

    @Column(columnDefinition = "TEXT")
    private String message;

    private Boolean isRead = false;
}
