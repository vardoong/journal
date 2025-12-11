package com.vardoong.journal.domain.notice.api.dto.request;

public record NoticeCommentCreateRequest(
        Long parentNoticeCommentId,
        String content
) {
}
