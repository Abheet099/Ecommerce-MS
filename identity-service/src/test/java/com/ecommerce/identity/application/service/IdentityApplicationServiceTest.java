package com.ecommerce.identity.application.service;

import com.ecommerce.identity.api.request.LoginRequest;
import com.ecommerce.identity.api.request.RegisterUserRequest;
import com.ecommerce.identity.domain.exception.DuplicateUserException;
import com.ecommerce.identity.domain.exception.InvalidCredentialsException;
import com.ecommerce.identity.infrastructure.config.JwtConfig;
import com.ecommerce.identity.infrastructure.config.JwtProperties;
import com.ecommerce.identity.infrastructure.persistence.InMemoryUserAccountRepository;
import com.nimbusds.jwt.SignedJWT;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.text.ParseException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class IdentityApplicationServiceTest {

    private static final String JWT_SECRET = "test-secret-key-that-is-at-least-32-bytes";
    private static final Clock CLOCK = Clock.fixed(Instant.parse("2026-01-01T10:00:00Z"), ZoneOffset.UTC);
    private static final JwtProperties JWT_PROPERTIES = new JwtProperties(
            "identity-service-test",
            JWT_SECRET,
            Duration.ofHours(1)
    );

    private final JwtTokenService jwtTokenService = new JwtTokenService(
            new JwtConfig().jwtEncoder(JWT_PROPERTIES),
            JWT_PROPERTIES,
            CLOCK
    );
    private final IdentityApplicationService service = new IdentityApplicationService(
            new InMemoryUserAccountRepository(),
            new BCryptPasswordEncoder(),
            jwtTokenService,
            CLOCK
    );

    @Test
    void registersCustomerWithNormalizedEmail() {
        var response = service.registerCustomer(new RegisterUserRequest("USER@example.com", "password123"));

        assertThat(response.email()).isEqualTo("user@example.com");
        assertThat(response.roles()).extracting(Enum::name).containsExactly("CUSTOMER");
        assertThat(response.createdAt()).isEqualTo(Instant.parse("2026-01-01T10:00:00Z"));
    }

    @Test
    void rejectsDuplicateEmail() {
        service.registerCustomer(new RegisterUserRequest("user@example.com", "password123"));

        assertThatThrownBy(() -> service.registerCustomer(new RegisterUserRequest("USER@example.com", "password123")))
                .isInstanceOf(DuplicateUserException.class);
    }

    @Test
    void logsInRegisteredUser() throws ParseException {
        var registered = service.registerCustomer(new RegisterUserRequest("user@example.com", "password123"));

        var response = service.login(new LoginRequest("user@example.com", "password123"));

        assertThat(response.tokenType()).isEqualTo("Bearer");
        assertThat(response.expiresInSeconds()).isEqualTo(3600);
        assertThat(response.accessToken()).contains(".");

        var claims = SignedJWT.parse(response.accessToken()).getJWTClaimsSet();

        assertThat(claims.getSubject()).isEqualTo(registered.userId().toString());
        assertThat(claims.getIssuer()).isEqualTo("identity-service-test");
        assertThat(claims.getStringClaim("email")).isEqualTo("user@example.com");
        assertThat(claims.getStringListClaim("roles")).containsExactly("CUSTOMER");
        assertThat(claims.getIssueTime().toInstant()).isEqualTo(Instant.parse("2026-01-01T10:00:00Z"));
        assertThat(claims.getExpirationTime().toInstant()).isEqualTo(Instant.parse("2026-01-01T11:00:00Z"));
    }

    @Test
    void rejectsInvalidPassword() {
        service.registerCustomer(new RegisterUserRequest("user@example.com", "password123"));

        assertThatThrownBy(() -> service.login(new LoginRequest("user@example.com", "wrong-password")))
                .isInstanceOf(InvalidCredentialsException.class);
    }
}
