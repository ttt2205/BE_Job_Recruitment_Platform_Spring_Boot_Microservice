package com.job_recruitment_platform.Notification.service.impl;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.job_recruitment_platform.Notification.domain.dto.ApplicationStatusDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationDto;
import com.job_recruitment_platform.Notification.domain.dto.UserDto;
import com.job_recruitment_platform.Notification.domain.entity.JobNotificationEntity;
import com.job_recruitment_platform.Notification.domain.response.ApiPageResponse;
import com.job_recruitment_platform.Notification.domain.response.JobNotificationResponse;
import com.job_recruitment_platform.Notification.mapper.JobNotificationMapper;
import com.job_recruitment_platform.Notification.repository.JobNotificationRepository;
import com.job_recruitment_platform.Notification.service.JobNotificationService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobNotificationServiceImpl implements JobNotificationService {

        private final JobNotificationRepository jobNotificationRepository;

        private final JobNotificationMapper jobNotificationMapper;

        @Override
        @Transactional
        public List<JobNotificationEntity> createListNotificationForCandidates(
                        List<UserDto> userIsCandidates,
                        JobNotificationDto jobNotificationDto) {

                if (userIsCandidates == null || userIsCandidates.isEmpty()) {
                        return Collections.emptyList();
                }

                List<JobNotificationEntity> notifications = userIsCandidates.stream()
                                .map(user -> JobNotificationEntity.builder()
                                                .userId(user.getId())
                                                .jobId(jobNotificationDto.getJobId())
                                                .type(jobNotificationDto.getType())
                                                .message(jobNotificationDto.getMesssage())
                                                .isRead(false)
                                                .build())
                                .collect(Collectors.toList());

                // Lưu tất cả notification vào database
                return jobNotificationRepository.saveAll(notifications);
        }

        @Override
        public ApiPageResponse<JobNotificationResponse> getAllJobNotificationsByUserId(Long userId, Pageable pageable) {
                try {
                        Page<JobNotificationEntity> notifications = jobNotificationRepository
                                        .findByUserIdOrderByCreatedAtDesc(userId, pageable);

                        Page<JobNotificationResponse> jobNotificationResponse = notifications
                                        .map(jobNotificationMapper::toJobNotificationResponse);
                        ApiPageResponse<JobNotificationResponse> response = ApiPageResponse
                                        .<JobNotificationResponse>builder()
                                        .statusCode(HttpStatus.OK.value())
                                        .message("Get job notifications successfully")
                                        .meta(ApiPageResponse.Meta.builder()
                                                        .currentPage(jobNotificationResponse.getNumber())
                                                        .pageSize(jobNotificationResponse.getSize())
                                                        .totalItems(jobNotificationResponse.getTotalElements())
                                                        .totalPages(jobNotificationResponse.getTotalPages())
                                                        .build())
                                        .results(jobNotificationResponse.getContent())
                                        .build();
                        return response;
                } catch (Exception e) {
                        log.error("Error fetching job notifications for userId {}: {}", userId, e.getMessage(), e);
                        throw e;
                }
        }

        @Override
        public JobNotificationEntity createApplicationStatusNotification(ApplicationStatusDto dto) {
                if (dto.getUserId() == null || dto.getJobId() == null) {
                        return null;
                }

                JobNotificationEntity entity = JobNotificationEntity.builder()
                                .userId(dto.getUserId())
                                .jobId(dto.getJobId())
                                .type(dto.getType())
                                .message(dto.getMessage())
                                .isRead(false)
                                .build();
                return jobNotificationRepository.save(entity);
        }
}
