package com.vardoong.journal.domain.notice.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record NoticeCreateRequest(
        @NotBlank
        @Size(min = 3, max = 100)
        @Schema(description = "제목")
        String title,

        @NotBlank
        @Size(min = 3)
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
