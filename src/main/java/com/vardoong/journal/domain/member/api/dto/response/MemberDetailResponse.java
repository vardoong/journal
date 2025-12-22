package com.vardoong.journal.domain.member.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Set;

@Schema(description = "회원 상세 조회 response")
public record MemberDetailResponse(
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
        @Schema(description = "도로 명 주소")
        String roadNameAddr,
        @Schema(description = "상세 주소")
        String dtlAddr,
        @Schema(description = "우편번호")
        String postcode,
        @Schema(description = "역할")
        Set<String> roleNames,
        @Schema(description = "생성일시")
        Instant createdAt,
        @Schema(description = "생성자")
        Long createdBy,
        @Schema(description = "수정일시")
        Instant updatedAt,
        @Schema(description = "수정자")
        Long updatedBy
) {}