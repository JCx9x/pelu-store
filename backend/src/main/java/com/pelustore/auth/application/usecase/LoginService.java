package com.pelustore.auth.application.usecase;

import com.pelustore.auth.application.port.in.LoginUseCase;
import com.pelustore.auth.domain.exception.AccountNotVerifiedException;
import com.pelustore.auth.domain.exception.UnauthorizedException;
import com.pelustore.common.infrastructure.security.JwtTokenProvider;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.domain.model.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

public class LoginService implements LoginUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public LoginService(UserRepositoryPort userRepositoryPort,
                        PasswordEncoder passwordEncoder,
                        JwtTokenProvider jwtTokenProvider) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @Override
    public LoginResult login(String email, String password) {
        User user = userRepositoryPort.findByEmail(email)
                .orElseThrow(UnauthorizedException::new);

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new UnauthorizedException();
        }
        if (!user.isEmailVerified()) {
            throw new AccountNotVerifiedException();
        }

        UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())))
                .build();

        String token = jwtTokenProvider.generateToken(userDetails);
        return new LoginResult(token, user.getEmail(), user.getRole().name());
    }
}
