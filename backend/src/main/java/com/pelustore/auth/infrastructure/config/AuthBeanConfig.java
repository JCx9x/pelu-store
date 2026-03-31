package com.pelustore.auth.infrastructure.config;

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
}
