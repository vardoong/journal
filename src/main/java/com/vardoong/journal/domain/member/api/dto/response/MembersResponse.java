package com.vardoong.journal.domain.member.api.dto.response;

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
@Schema(description = "전체 회원 목록 조회 response")
public class MembersResponse {
    @Schema(description = "회원 목록", name = "MemberListItemResponse", implementation = MemberSummaryResponse.class)
    private List<MemberSummaryResponse> items;

    @Schema(description = "페이징 정보")
    private PageMeta pageMeta;
}