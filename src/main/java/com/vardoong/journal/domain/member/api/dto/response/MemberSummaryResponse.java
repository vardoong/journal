package com.vardoong.journal.domain.member.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Set;

@Schema(description = "회원 목록용 dto")
public record MemberSummaryResponse(
        @Schema(description = "회원 키")
        Long id,
        @Schema(description = "이메일")
        String email,
        @Schema(description = "이름")
        String name,
        @Schema(description = "폰 번호")
        String mobileNo,
        @Schema(description = "별명")
        String nickname,
        @Schema(description = "상태")
        String status,
        @Schema(description = "잠금 여부")
        boolean locked,
        @Schema(description = "역할")
        Set<String> roleNames,
        @Schema(description = "생성일시")
        Instant createdAt
) {}