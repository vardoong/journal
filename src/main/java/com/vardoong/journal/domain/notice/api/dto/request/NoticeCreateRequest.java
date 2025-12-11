package com.vardoong.journal.domain.notice.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

public record NoticeCreateRequest(
        @Schema(description = "제목")
        String title,

        @Schema(description = "내용")
        String content,

        @Schema(description = "고정여부")
        boolean pinned,

        @Schema(description = "노출 시작일", example = "2025-12-11T00:00:00Z")
        Instant exposureStartAt,

        @Schema(description = "노출 종료일", example = "2025-12-18T00:00:00Z")
        Instant exposureEndAt
) {
}
