package com.vardoong.journal.domain.member.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description = "회원 목록용 dto")
public record MemberListItemResponse(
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
        @Schema(description = "생성일시")
        Instant createdAt,
        @Schema(description = "생성자")
        Long createdBy,
        @Schema(description = "수정일시")
        Instant updatedAt,
        @Schema(description = "수정자")
        Long updatedBy
) {}