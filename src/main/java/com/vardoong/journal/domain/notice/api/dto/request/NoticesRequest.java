package com.vardoong.journal.domain.notice.api.dto.request;

import org.springframework.data.domain.Sort;

public record NoticesRequest(
) {
    public Sort toSort() {
        return NoticeSortType.PINNED.toSort(Sort.Direction.DESC)
                .and(NoticeSortType.CREATED_AT.toSort(Sort.Direction.DESC));
    }
}
