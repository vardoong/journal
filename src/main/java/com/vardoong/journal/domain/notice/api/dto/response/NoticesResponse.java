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
@Schema(description = "전체 공지사항 목록 조회 response")
public class NoticesResponse {
    @Schema(description = "공지사항 목록", name = "NoticeListItemResponse", implementation = NoticeSummaryResponse.class)
    private List<NoticeSummaryResponse> items;

    @Schema(description = "페이징 정보")
    private PageMeta pageMeta;
}
