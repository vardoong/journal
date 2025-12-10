package com.vardoong.journal.domain.notice.api.dto.request;

import java.time.Instant;

public record NoticeCreateRequest(
        String title,
        String content,
        boolean isPinned,
        Instant exposureStartAt,
        Instant exposureEndAt
) {
}
