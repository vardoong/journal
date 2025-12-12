package com.vardoong.journal.domain.notice.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "공지사항 댓글 조회 목록용 dto")
public record NoticeCommentSummaryResponse(

        @Schema(description = "공지사항 댓글 id")
        long noticeCommentId,

        @Schema(description = "내용")
        String content
) {
}
