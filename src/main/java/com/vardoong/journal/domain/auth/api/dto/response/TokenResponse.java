package com.vardoong.journal.domain.auth.api.dto.response;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {}
