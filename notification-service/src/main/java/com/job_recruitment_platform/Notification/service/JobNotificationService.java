package com.job_recruitment_platform.Notification.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.job_recruitment_platform.Notification.domain.dto.ApplicationStatusDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationDto;
import com.job_recruitment_platform.Notification.domain.dto.UserDto;
import com.job_recruitment_platform.Notification.domain.entity.JobNotificationEntity;
import com.job_recruitment_platform.Notification.domain.response.ApiPageResponse;
import com.job_recruitment_platform.Notification.domain.response.JobNotificationResponse;

public interface JobNotificationService {
    public List<JobNotificationEntity> createListNotificationForCandidates(List<UserDto> userIsCandidates,
            JobNotificationDto jobNotificationDto);

    public ApiPageResponse<JobNotificationResponse> getAllJobNotificationsByUserId(Long userId, Pageable pageable);

    public JobNotificationEntity createApplicationStatusNotification(ApplicationStatusDto dto);
}
