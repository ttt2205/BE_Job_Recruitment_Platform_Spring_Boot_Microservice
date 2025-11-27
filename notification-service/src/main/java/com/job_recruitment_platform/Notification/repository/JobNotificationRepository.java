package com.job_recruitment_platform.Notification.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.job_recruitment_platform.Notification.domain.entity.JobNotificationEntity;

@Repository
public interface JobNotificationRepository extends JpaRepository<JobNotificationEntity, Long> {
    public Page<JobNotificationEntity> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
}
