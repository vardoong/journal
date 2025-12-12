package com.vardoong.journal.domain.notice.api.dto.response;

import com.vardoong.journal.global.response.PageMeta;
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
@Schema(description = "[관리자] 전체 공지사항 목록 조회 response")
public class NoticesAdminResponse {
    @Schema(description = "공지사항 목록", name = "NoticeListItemAdminResponse", implementation = NoticeSummaryAdminResponse.class)
    private List<NoticeSummaryAdminResponse> items;

    @Schema(description = "페이징 정보")
    private PageMeta pageMeta;
}
