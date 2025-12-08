package com.vardoong.journal.domain.notice.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 목록용 dto")
public record NoticeListItemResponse(
        @Schema(description = "공지사항 키")
        Long id,

        @Schema(description = "공지사항 제목")
        String title,

        @Schema(description = "고정 여부")
        boolean isPinned,

        @Schema(description = "조회수")
        Integer viewCount
) {
}
