package com.job_recruitment_platform.Notification.service.impl;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.job_recruitment_platform.Notification.domain.dto.UserDto;
import com.job_recruitment_platform.Notification.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final WebClient webClient;

    @Override
    public List<UserDto> getAllCandidatesFromMainService() {
        try {
            return webClient.get()
                    .uri("/api/v1/user/candidates/web-client")
                    .retrieve()
                    .bodyToFlux(UserDto.class)
                    .collectList()
                    .block(); // đồng bộ, hoặc dùng Mono/Flux để async
        } catch (Exception e) {
            log.error("Error calling main service: {}", e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    @Override
    public UserDto getUserDetailByUserIdFromMainService(Long userId) {
        try {
            return webClient.get()
                    .uri("/api/v1/user/detail/" + userId + "/web-client")
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .block(); // Blocking để xử lý đồng bộ (nếu cần)
        } catch (Exception e) {
            log.error("Error calling main service for userId {}: {}", userId, e.getMessage(), e);
            return null; // hoặc throw custom exception
        }
    }
}
