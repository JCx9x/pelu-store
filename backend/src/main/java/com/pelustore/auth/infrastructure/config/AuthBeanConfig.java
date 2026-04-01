package com.pelustore.auth.infrastructure.config;

import com.pelustore.auth.application.port.out.AccountTokenRepositoryPort;
import com.pelustore.auth.application.port.out.EmailSenderPort;
import com.pelustore.auth.application.usecase.AccountSecurityService;
import com.pelustore.auth.application.usecase.LoginService;
import com.pelustore.common.infrastructure.security.JwtTokenProvider;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AuthBeanConfig {

    @Bean
    public LoginService loginService(UserRepositoryPort userRepositoryPort,
                                     PasswordEncoder passwordEncoder,
                                     JwtTokenProvider jwtTokenProvider) {
        return new LoginService(userRepositoryPort, passwordEncoder, jwtTokenProvider);
    }

    @Bean
    public AccountSecurityService accountSecurityService(UserRepositoryPort userRepositoryPort,
                                                         AccountTokenRepositoryPort accountTokenRepositoryPort,
                                                         EmailSenderPort emailSenderPort,
                                                         PasswordEncoder passwordEncoder,
                                                         AuthEmailProperties authEmailProperties) {
        return new AccountSecurityService(
                userRepositoryPort,
                accountTokenRepositoryPort,
                emailSenderPort,
                passwordEncoder,
                authEmailProperties
        );
    }
}
