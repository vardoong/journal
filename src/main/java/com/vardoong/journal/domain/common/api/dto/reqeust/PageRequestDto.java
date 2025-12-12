package com.vardoong.journal.domain.common.api.dto.reqeust;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public record PageRequestDto(
        @Schema(description = "페이지 번호 (1부터 시작)", defaultValue = "1", example = "1")
        @Min(1)
        Integer page,

        @Schema(description = "페이지 크기", defaultValue = "10", example = "10")
        @Min(1)
        Integer size
) {
    public int pageOrDefault() {
        return page != null ? page : 1;
    }

    public int sizeOrDefault() {
        return size != null ? size : 10;
    }

    public Pageable toPageable(Sort sort) {
        return PageRequest.of(pageOrDefault() - 1, sizeOrDefault(), sort);
    }
}