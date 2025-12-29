package com.vardoong.journal.domain.notice.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record NoticesAdminRequest(
        @Schema(description = "검색어")
        String q,

        @Schema(description = "고정여부")
        Boolean pinned,

        @Schema(description = "삭제여부")
        Boolean deleted,

        @Schema(description = "노출 시작일 검색 기간")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate exposureStartFrom,

        @Schema(description = "노출 시작일 검색 기간")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate exposureStartTo,

        @Schema(description = "노출 종료일 검색 기간")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate exposureEndFrom,

        @Schema(description = "노출 종료일 검색 기간")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate exposureEndTo,

        @Schema(description = "정렬 필드", defaultValue = "CREATED_AT", example = "CREATED_AT")
        NoticeSortType sort,

        @Schema(description = "정렬 방향", defaultValue = "DESC", example = "DESC")
        Sort.Direction direction
) {
    public NoticesAdminRequest {
        sort = (sort == null) ? NoticeSortType.CREATED_AT : sort;
        direction = (direction == null) ? Sort.Direction.DESC : direction;
    }

    public Sort toSort() {
        return sort.toSort(direction);
    }
}