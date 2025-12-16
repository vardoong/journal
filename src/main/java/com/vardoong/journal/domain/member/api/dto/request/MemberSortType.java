package com.vardoong.journal.domain.member.api.dto.request;

import com.vardoong.journal.domain.common.api.dto.reqeust.SortType;
import lombok.Getter;

@Getter
public enum MemberSortType implements SortType {
    CREATED_AT("createdAt"),
    EMAIL("email"),
    NAME("name");

    private final String property;

    MemberSortType(String property) {
        this.property = property;
    }
}
