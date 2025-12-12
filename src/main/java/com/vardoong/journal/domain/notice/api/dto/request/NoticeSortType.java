package com.vardoong.journal.domain.notice.api.dto.request;

import com.vardoong.journal.domain.common.api.dto.reqeust.SortType;
import lombok.Getter;

@Getter
public enum NoticeSortType implements SortType {
    CREATED_AT("createdAt"),
    VIEW_COUNT("viewCount"),
    PINNED("pinned");

    private final String property;

    NoticeSortType(String property) {
        this.property = property;
    }

    @Override
    public String getProperty() {
        return property;
    }
}
