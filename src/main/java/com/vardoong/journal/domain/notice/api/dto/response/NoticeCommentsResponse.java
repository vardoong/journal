package com.vardoong.journal.domain.notice.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Schema(description = "공지사항 댓글 조회 response")
public class NoticeCommentsResponse {

    @Schema(description = "공지사항 댓글", name = "NoticeCommentItemResponse", implementation = NoticeCommentSummaryResponse.class)
    List<NoticeCommentSummaryResponse> items;
}
