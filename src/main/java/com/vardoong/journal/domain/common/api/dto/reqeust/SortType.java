package com.vardoong.journal.domain.common.api.dto.reqeust;

import org.springframework.data.domain.Sort;

@FunctionalInterface
public interface SortType {

    /**
     * 정렬 기준 필드명
     */
    String getProperty();

    /**
     * 요청으로 받은 방향까지 적용해서 Sort 생성
     */
    default Sort toSort(Sort.Direction direction) {
        return Sort.by(direction, getProperty());
    }
}
