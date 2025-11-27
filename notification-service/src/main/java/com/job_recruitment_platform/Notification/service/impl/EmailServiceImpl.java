package com.job_recruitment_platform.Notification.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.job_recruitment_platform.Notification.domain.dto.ApplicationStatusDto;
import com.job_recruitment_platform.Notification.domain.dto.JobNotificationDto;
import com.job_recruitment_platform.Notification.service.EmailService;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import jakarta.mail.MessagingException; // cho MessagingException
import org.thymeleaf.context.Context; // cho Context

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    public void sendApplicationEmail(String to, ApplicationStatusDto dto) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            Context context = new Context();
            context.setVariable("dto", dto);
            context.setVariable("linkJobFrontendUrl", frontendUrl + "/job-single-v3/" + dto.getJobId());

            String htmlContent = templateEngine.process("email/application-status-notification", context);

            helper.setTo(to);
            helper.setSubject("Application Status Update: ");
            helper.setText(htmlContent, true); // true = html

            mailSender.send(message);
        } catch (MessagingException e) {
            log.error("Failed to send email to {}: {}", to, e.getMessage(), e);
        }
    }
}
