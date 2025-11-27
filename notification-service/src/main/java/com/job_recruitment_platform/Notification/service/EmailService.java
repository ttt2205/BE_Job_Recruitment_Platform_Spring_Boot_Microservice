package com.job_recruitment_platform.Notification.service;

import com.job_recruitment_platform.Notification.domain.dto.ApplicationStatusDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationDto;

public interface EmailService {
    public void sendApplicationEmail(String to, ApplicationStatusDto dto);
}
