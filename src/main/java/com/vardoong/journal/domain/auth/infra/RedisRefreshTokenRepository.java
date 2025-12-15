package com.vardoong.journal.domain.auth.infra;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RedisRefreshTokenRepository implements RefreshTokenRepository {

    private static final String PREFIX = "refresh:";
    private final StringRedisTemplate redisTemplate;

    @Override
    public void save(Long memberId, String refreshToken, Duration ttl) {
        redisTemplate.opsForValue()
                .set(PREFIX + memberId, refreshToken, ttl);
    }

    @Override
    public Optional<String> find(Long memberId) {
        return Optional.ofNullable(
                redisTemplate.opsForValue().get(PREFIX + memberId)
        );
    }

    @Override
    public void delete(Long memberId) {
        redisTemplate.delete(PREFIX + memberId);
    }
}