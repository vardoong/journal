package com.vardoong.journal.domain.notice.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "공지사항 상세 조회 response")
public record NoticeDetailResponse(
        @Schema(description = "공지사항 키")
        Long id,

        @Schema(description = "공지사항 제목")
        String title,

        @Schema(description = "공지사항 내용")
        String content,

        @Schema(description = "고정 여부")
        boolean pinned,

        @Schema(description = "노출 시작일")
        Instant exposureStartAt,

        @Schema(description = "노출 종료일")
        Instant exposureEndAt,

        @Schema(description = "조회수")
        Integer viewCount,

        @Schema(description = "삭제 여부")
        boolean deleted,

        @Schema(description = "생성 일시")
        Instant createdAt,

        @Schema(description = "수정 일시")
        Instant updatedAt
) {
}