package com.vardoong.journal.domain.notice.api.dto.request;

import java.time.Instant;

public record NoticeUpdateRequest(
        String title,
        String content,
        Boolean isPinned,
        Instant exposureStartAt,
        Instant exposureEndAt
) {
}
