package com.pelustore.auth.application.usecase;

import com.pelustore.auth.application.port.in.AccountVerificationUseCase;
import com.pelustore.auth.application.port.in.PasswordRecoveryUseCase;
import com.pelustore.auth.application.port.out.AccountTokenRepositoryPort;
import com.pelustore.auth.application.port.out.EmailSenderPort;
import com.pelustore.auth.domain.exception.InvalidOrExpiredTokenException;
import com.pelustore.auth.domain.model.AuthTokenType;
import com.pelustore.auth.infrastructure.config.AuthEmailProperties;
import com.pelustore.common.domain.exception.EntityNotFoundException;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

@RequiredArgsConstructor
public class AccountSecurityService implements AccountVerificationUseCase, PasswordRecoveryUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final AccountTokenRepositoryPort tokenRepositoryPort;
    private final EmailSenderPort emailSenderPort;
    private final PasswordEncoder passwordEncoder;
    private final AuthEmailProperties emailProperties;

    @Override
    @Transactional
    public void sendVerificationEmail(String email) {
        User user = userRepositoryPort.findByEmail(email).orElse(null);
        if (user == null || user.isEmailVerified()) {
            return;
        }

        tokenRepositoryPort.invalidateActiveTokens(email, AuthTokenType.EMAIL_VERIFICATION);
        String token = tokenRepositoryPort.createToken(
                email,
                AuthTokenType.EMAIL_VERIFICATION,
                Duration.ofMinutes(emailProperties.verificationTokenTtlMinutes())
        );

        String verificationUrl = buildUrl(emailProperties.verifyPath(), token);
        String subject = "Verifica tu cuenta en PeluStore";
        String html = """
                <h2>Verifica tu cuenta</h2>
                <p>Gracias por registrarte en PeluStore.</p>
                <p>Haz clic en el siguiente enlace para verificar tu cuenta:</p>
                <p><a href=\"%s\">Verificar cuenta</a></p>
                <p>Si no solicitaste este registro, ignora este mensaje.</p>
                """.formatted(verificationUrl);

        emailSenderPort.sendHtml(email, subject, html);
    }

    @Override
    @Transactional
    public void verifyEmail(String token) {
        String email = tokenRepositoryPort.consumeTokenAndGetEmail(token, AuthTokenType.EMAIL_VERIFICATION)
                .orElseThrow(InvalidOrExpiredTokenException::new);

        User user = userRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario", email));

        user.markEmailVerified();
        userRepositoryPort.save(user);
    }

    @Override
    @Transactional
    public void requestPasswordReset(String email) {
        User user = userRepositoryPort.findByEmail(email).orElse(null);
        if (user == null) {
            return;
        }

        tokenRepositoryPort.invalidateActiveTokens(email, AuthTokenType.PASSWORD_RESET);
        String token = tokenRepositoryPort.createToken(
                email,
                AuthTokenType.PASSWORD_RESET,
                Duration.ofMinutes(emailProperties.resetTokenTtlMinutes())
        );

        String resetUrl = buildUrl(emailProperties.resetPasswordPath(), token);
        String subject = "Restablece tu contraseña en PeluStore";
        String html = """
                <h2>Recuperación de contraseña</h2>
                <p>Recibimos una solicitud para restablecer tu contraseña.</p>
                <p>Puedes cambiarla desde este enlace:</p>
                <p><a href=\"%s\">Restablecer contraseña</a></p>
                <p>Si no solicitaste este cambio, ignora este correo.</p>
                """.formatted(resetUrl);

        emailSenderPort.sendHtml(email, subject, html);
    }

    @Override
    @Transactional
    public void resetPassword(String token, String newPassword) {
        String email = tokenRepositoryPort.consumeTokenAndGetEmail(token, AuthTokenType.PASSWORD_RESET)
                .orElseThrow(InvalidOrExpiredTokenException::new);

        User user = userRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Usuario", email));

        user.changePassword(passwordEncoder.encode(newPassword));
        userRepositoryPort.save(user);
    }

    private String buildUrl(String path, String token) {
        String baseUrl = emailProperties.frontendBaseUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }

        String route = path.startsWith("/") ? path : "/" + path;
        String encodedToken = URLEncoder.encode(token, StandardCharsets.UTF_8);
        return baseUrl + route + "?token=" + encodedToken;
    }
}
