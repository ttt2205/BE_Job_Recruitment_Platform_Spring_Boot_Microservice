package com.job_recruitment_platform.Notification.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job_recruitment_platform.Notification.domain.response.ApiPageResponse;
import com.job_recruitment_platform.Notification.domain.response.JobNotificationResponse;
import com.job_recruitment_platform.Notification.service.JobNotificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1/notification")
@RequiredArgsConstructor
public class NotificationCotroller {

    private final JobNotificationService jobNotificationService;

    @GetMapping("/jobs/{userId}")
    public ResponseEntity<ApiPageResponse<JobNotificationResponse>> getPageJobNotifications(
            @PathVariable("userId") Long userId,
            @PageableDefault(size = 50, page = 0, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        ApiPageResponse<JobNotificationResponse> response = jobNotificationService.getAllJobNotificationsByUserId(
                userId, pageable);
        return ResponseEntity.ok(response);
    }

}
