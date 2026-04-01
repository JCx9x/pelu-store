package com.pelustore.auth.infrastructure.adapter.out.email;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pelustore.auth.application.port.out.EmailSenderPort;
import com.pelustore.auth.infrastructure.config.AuthEmailProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class ResendEmailSenderAdapter implements EmailSenderPort {

    private static final String RESEND_ENDPOINT = "https://api.resend.com/emails";

    private final AuthEmailProperties emailProperties;
    private final ObjectMapper objectMapper;

    @Override
    public void sendHtml(String to, String subject, String html) {
        String apiKey = emailProperties.resend() != null ? emailProperties.resend().apiKey() : null;
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("RESEND_API_KEY no está configurada");
        }

        String fromName = emailProperties.from() != null ? emailProperties.from().name() : "peluqueria";
        String fromAddress = emailProperties.from() != null ? emailProperties.from().address() : "onboarding@resend.dev";
        String from = fromName + " <" + fromAddress + ">";

        try {
            String payload = objectMapper.writeValueAsString(Map.of(
                    "from", from,
                    "to", new String[]{to},
                    "subject", subject,
                    "html", html
            ));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(RESEND_ENDPOINT))
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                log.error("Error enviando email con Resend. status={}, body={}", response.statusCode(), response.body());
                throw new IllegalStateException("No se pudo enviar el email de verificación");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Error al comunicarse con Resend", e);
        } catch (IOException e) {
            throw new IllegalStateException("Error al comunicarse con Resend", e);
        }
    }
}
