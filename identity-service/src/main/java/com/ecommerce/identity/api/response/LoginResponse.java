package com.ecommerce.identity.api.response;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresInSeconds
) {
}

