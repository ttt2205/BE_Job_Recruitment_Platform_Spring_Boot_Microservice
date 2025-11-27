package com.job_recruitment_platform.Notification.domain.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiPageResponse<T> {
    private int statusCode;
    private String message;
    private List<T> results;
    private Meta meta;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Meta {
        private long totalItems;
        private int currentPage;
        private int pageSize;
        private int totalPages;
    }
}
