package com.vardoong.journal.domain.auth.infra;

import java.time.Duration;
import java.util.Optional;

public interface RefreshTokenRepository {
    void save(Long memberId, String refreshToken, Duration ttl);

    Optional<String> find(Long memberId);

    void delete(Long memberId);
}