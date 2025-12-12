package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.domain.Page;

@Schema(description = "페이징 메타 정보")
@Getter
@AllArgsConstructor
public class PageMeta {

    @Schema(description = "현재 페이지 (1부터 시작)")
    private int page;

    @Schema(description = "페이지 크기")
    private int size;

    @Schema(description = "전체 개수")
    private long totalCount;

    @Schema(description = "전체 페이지 수")
    private int totalPages;

    @Schema(description = "다음 페이지 존재 여부")
    private boolean hasNext;

    public static PageMeta from(Page<?> page) {
        return new PageMeta(
                page.getNumber() + 1,
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.hasNext()
        );
    }
}