package com.ecommerce.identity.domain.model;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record UserAccount(
        UUID id,
        String email,
        String passwordHash,
        Set<Role> roles,
        Instant createdAt
) {
}

