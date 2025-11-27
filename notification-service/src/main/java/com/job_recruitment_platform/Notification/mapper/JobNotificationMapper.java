package com.job_recruitment_platform.Notification.mapper;

import org.mapstruct.Mapper;

import com.job_recruitment_platform.Notification.domain.dto.JobNotificationWebSocketDto;
import com.job_recruitment_platform.Notification.domain.entity.JobNotificationEntity;
import com.job_recruitment_platform.Notification.domain.response.JobNotificationResponse;

@Mapper(componentModel = "spring")
public interface JobNotificationMapper {
    JobNotificationResponse toJobNotificationResponse(JobNotificationEntity jobNotificationEntity);

    JobNotificationWebSocketDto toJobNotificationWebSocketDto(JobNotificationEntity jobNotificationEntity);
}
