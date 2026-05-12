package com.ecommerce.identity.application.service;

import com.ecommerce.identity.api.request.LoginRequest;
import com.ecommerce.identity.api.request.RegisterUserRequest;
import com.ecommerce.identity.api.response.LoginResponse;
import com.ecommerce.identity.api.response.RegisterUserResponse;
import com.ecommerce.identity.application.port.UserAccountRepository;
import com.ecommerce.identity.domain.exception.DuplicateUserException;
import com.ecommerce.identity.domain.exception.InvalidCredentialsException;
import com.ecommerce.identity.domain.model.Role;
import com.ecommerce.identity.domain.model.UserAccount;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

@Service
public class IdentityApplicationService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;
    private final Clock clock;

    public IdentityApplicationService(
            UserAccountRepository userAccountRepository,
            PasswordEncoder passwordEncoder,
            JwtTokenService jwtTokenService,
            Clock clock
    ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
        this.clock = clock;
    }

    public RegisterUserResponse registerCustomer(RegisterUserRequest request) {
        String normalizedEmail = normalizeEmail(request.email());
        UserAccount user = new UserAccount(
                UUID.randomUUID(),
                normalizedEmail,
                passwordEncoder.encode(request.password()),
                Set.of(Role.CUSTOMER),
                Instant.now(clock)
        );

        if (!userAccountRepository.saveIfAbsent(user)) {
            throw new DuplicateUserException(normalizedEmail);
        }

        return new RegisterUserResponse(user.id(), user.email(), user.roles(), user.createdAt());
    }

    public LoginResponse login(LoginRequest request) {
        String normalizedEmail = normalizeEmail(request.email());
        UserAccount user = userAccountRepository.findByEmail(normalizedEmail)
                .orElseThrow(InvalidCredentialsException::new);
        if (!passwordEncoder.matches(request.password(), user.passwordHash())) {
            throw new InvalidCredentialsException();
        }

        return jwtTokenService.createAccessToken(user);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
