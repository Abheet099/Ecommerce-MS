package com.ecommerce.identity.api.response;

import com.ecommerce.identity.domain.model.Role;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record RegisterUserResponse(
        UUID userId,
        String email,
        Set<Role> roles,
        Instant createdAt
) {
}

