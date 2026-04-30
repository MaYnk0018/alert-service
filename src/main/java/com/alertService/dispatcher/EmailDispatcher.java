package com.alertService.dispatcher;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailDispatcher {

    private final JavaMailSender mailSender;

    @Value("${logmind.alert.from-address}")
    private String fromAddress;

    public void send(String toAddress, Map<String, Object> payload) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(fromAddress);
            helper.setTo(toAddress);
            helper.setSubject("[LogMind " + payload.get("severity") + "] Anomaly in " + payload.get("serviceId"));
            helper.setText(String.valueOf(payload), false);
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Email dispatch failed: " + e.getMessage(), e);
        }
    }
}

