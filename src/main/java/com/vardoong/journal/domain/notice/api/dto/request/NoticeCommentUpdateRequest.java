package com.vardoong.journal.domain.notice.api.dto.request;

public record NoticeCommentUpdateRequest(
        Long parentNoticeCommentId,
        String content
) {
}
