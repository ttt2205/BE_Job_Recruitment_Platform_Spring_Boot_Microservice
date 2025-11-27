package com.job_recruitment_platform.Notification.service;

import java.util.List;

import com.job_recruitment_platform.Notification.domain.dto.UserDto;

public interface UserService {
    public List<UserDto> getAllCandidatesFromMainService();

    public UserDto getUserDetailByUserIdFromMainService(Long userId);
}
