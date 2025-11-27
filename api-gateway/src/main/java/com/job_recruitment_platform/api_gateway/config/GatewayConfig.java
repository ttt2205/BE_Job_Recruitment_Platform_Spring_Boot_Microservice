package com.job_recruitment_platform.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
        @Bean
        public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
                return builder.routes()

                                // Route cho job-recruitment-platform-service
                                .route("job_service_route", r -> r
                                                .path(
                                                                "/api/v1/auth/**",
                                                                "/api/v1/candidate/**",
                                                                "/api/v1/company/**",
                                                                "/api/v1/application/**",
                                                                "/api/v1/candidate-about/**",
                                                                "/api/v1/admin/candidates/**",
                                                                "/api/v1/conversations/**",
                                                                "/api/v1/admin/companies/**",
                                                                "/api/v1/job/**",
                                                                "/api/v1/resume/**",
                                                                "/api/v1/upload/**",
                                                                "/api/v1/admin/users/**",
                                                                "/api/v1/user/**",
                                                                "/api/v1/ai-cv/**")
                                                .filters(f -> f
                                                                .addRequestHeader("X-From-Gateway", "true"))
                                                .uri("lb://job-recruitment-platform-service"))

                                // Route cho notification-service
                                .route("notification_service_route", r -> r
                                                .path("/api/v1/notification/**")
                                                .filters(f -> f
                                                                .addRequestHeader("X-From-Gateway", "true"))
                                                .uri("lb://notification-service"))

                                .build();
        }
}
