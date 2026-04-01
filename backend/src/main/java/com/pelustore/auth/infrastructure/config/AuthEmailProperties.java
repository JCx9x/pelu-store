package com.pelustore.auth.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.email")
public record AuthEmailProperties(
        String frontendBaseUrl,
        String verifyPath,
        String resetPasswordPath,
        long verificationTokenTtlMinutes,
        long resetTokenTtlMinutes,
        From from,
        Resend resend
) {
    public record From(String name, String address) {}
    public record Resend(String apiKey) {}
}
