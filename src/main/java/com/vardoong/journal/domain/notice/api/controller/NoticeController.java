package com.vardoong.journal.domain.notice.api.controller;

import com.vardoong.journal.domain.notice.api.dto.response.NoticeListItemResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticesResponse;
import com.vardoong.journal.domain.notice.application.service.NoticeQueryService;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.infra.NoticeMapper;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
import com.vardoong.journal.global.response.ResponseFactory;
import com.vardoong.journal.global.response.ResultResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/notices")
@Tag(name = "[일반] 공지사항")
public class NoticeController {

    private final NoticeQueryService noticeQueryService;
    private final NoticeMapper noticeMapper;

    @GetMapping
    @Operation(summary = "전체 공지사항 목록 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticesResponse.class)))
    public ResponseEntity<ResultResponse<NoticesResponse>> getNotices() {

        List<Notice> notices = noticeQueryService.getNotices(false);
        List<NoticeListItemResponse> items = noticeMapper.toListItemResponse(notices);

        return ResponseFactory.ok(
                NoticesResponse.builder()
                        .items(items)
                        .build()
        );
    }

    @GetMapping("/{noticeId}")
    @Operation(summary = "공지사항 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticeResponse.class)))
    public ResponseEntity<ResultResponse<NoticeResponse>> getNotice(@PathVariable long noticeId) {

        Notice notice = noticeQueryService.getNotice(noticeId, false);

        return ResponseFactory.ok(
                noticeMapper.toNoticeResponse(notice)
        );
    }
}
