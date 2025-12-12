package com.vardoong.journal.domain.notice.api.controller.admin;

import com.vardoong.journal.domain.common.api.dto.reqeust.PageRequestDto;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCreateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeUpdateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticesAdminRequest;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeDetailResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeSummaryAdminResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticesAdminResponse;
import com.vardoong.journal.domain.notice.application.service.NoticeCommandService;
import com.vardoong.journal.domain.notice.application.service.NoticeQueryService;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.infra.NoticeMapper;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
import com.vardoong.journal.global.response.PageMeta;
import com.vardoong.journal.global.response.ResponseFactory;
import com.vardoong.journal.global.response.ResultResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/admin/notices")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "[관리자] 공지사항")
public class NoticeAdminController {

    private final NoticeQueryService noticeQueryService;
    private final NoticeCommandService noticeCommandService;
    private final NoticeMapper noticeMapper;

    @GetMapping
    @Operation(summary = "전체 공지사항 목록 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticesAdminResponse.class)))
    public ResponseEntity<ResultResponse<NoticesAdminResponse>> getNotices(
            @ParameterObject @Valid PageRequestDto pageRequestDto,
            @ParameterObject @Valid NoticesAdminRequest request
    ) {

        Page<Notice> notices = noticeQueryService.getNotices(pageRequestDto, request);
        List<NoticeSummaryAdminResponse> items = noticeMapper.toListItemAdminResponse(notices.getContent());

        return ResponseFactory.ok(
                NoticesAdminResponse.builder()
                        .items(items)
                        .pageMeta(PageMeta.from(notices))
                        .build()
        );
    }

    @GetMapping("/{noticeId}")
    @Operation(summary = "공지사항 상세 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticeDetailResponse.class)))
    public ResponseEntity<ResultResponse<NoticeDetailResponse>> getNotice(@PathVariable long noticeId) {

        Notice notice = noticeQueryService.getNotice(noticeId, true);

        return ResponseFactory.ok(
                noticeMapper.toNoticeResponse(notice)
        );
    }

    @PostMapping
    @Operation(summary = "공지사항 등록")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> createNotice(
            @Valid @RequestBody NoticeCreateRequest request
    ) {
        noticeCommandService.createNotice(request);

        return ResponseFactory.ok();
    }

    @PatchMapping("/{noticeId}")
    @Operation(summary = "공지사항 수정")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> updateNotice(
            @PathVariable long noticeId,
            @Valid @RequestBody NoticeUpdateRequest request
    ) {
        noticeCommandService.updateNotice(noticeId, request);

        return ResponseFactory.ok();
    }

    @DeleteMapping("/{noticeId}")
    @Operation(summary = "공지사항 삭제")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> deleteNotice(
            @PathVariable long noticeId
    ) {
        noticeCommandService.deleteNotice(noticeId);

        return ResponseFactory.ok();
    }

    @PostMapping("/{noticeId}/restore")
    @Operation(summary = "공지사항 복구")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> restoreNotice(
            @PathVariable long noticeId
    ) {
        noticeCommandService.restoreNotice(noticeId);

        return ResponseFactory.ok();
    }
}
