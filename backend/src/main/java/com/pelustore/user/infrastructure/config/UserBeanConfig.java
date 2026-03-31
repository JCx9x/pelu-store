package com.pelustore.user.infrastructure.config;

import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.application.usecase.GetUserService;
import com.pelustore.user.application.usecase.RegisterUserService;
import com.pelustore.user.application.usecase.UpdateUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UserBeanConfig {

    @Bean
    public RegisterUserService registerUserService(UserRepositoryPort userRepositoryPort,
                                                   PasswordEncoder passwordEncoder) {
        return new RegisterUserService(userRepositoryPort, passwordEncoder);
    }

    @Bean
    public GetUserService getUserService(UserRepositoryPort userRepositoryPort) {
        return new GetUserService(userRepositoryPort);
    }

    @Bean
    public UpdateUserService updateUserService(UserRepositoryPort userRepositoryPort) {
        return new UpdateUserService(userRepositoryPort);
    }
}
