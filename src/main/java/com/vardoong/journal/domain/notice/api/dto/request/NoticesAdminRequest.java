package com.vardoong.journal.domain.notice.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.data.domain.Sort;

public record NoticesAdminRequest(
        @Schema(description = "검색어")
        String searchText,
        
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