package com.vardoong.journal.domain.notice.api.controller;

import com.vardoong.journal.domain.common.api.dto.reqeust.PageRequestDto;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCommentCreateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCommentUpdateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticesRequest;
import com.vardoong.journal.domain.notice.api.dto.response.*;
import com.vardoong.journal.domain.notice.application.service.NoticeCommandService;
import com.vardoong.journal.domain.notice.application.service.NoticeQueryService;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.infra.NoticeMapper;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
import com.vardoong.journal.global.dto.MemberPrincipal;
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
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/notices")
@Tag(name = "[일반] 공지사항")
public class NoticeController {

    private final NoticeQueryService noticeQueryService;
    private final NoticeCommandService noticeCommandService;
    private final NoticeMapper noticeMapper;

    @GetMapping
    @Operation(summary = "전체 공지사항 목록 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticesResponse.class)))
    public ResponseEntity<ResultResponse<NoticesResponse>> getNotices(
            @ParameterObject @Valid PageRequestDto pageRequestDto,
            @ParameterObject NoticesRequest request
    ) {

        Page<Notice> notices = noticeQueryService.getNotices(pageRequestDto, request);
        List<NoticeSummaryResponse> items = noticeMapper.toListItemResponse(notices.getContent());

        return ResponseFactory.ok(
                NoticesResponse.builder()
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

        Notice notice = noticeQueryService.getNotice(noticeId, false);

        return ResponseFactory.ok(
                noticeMapper.toNoticeResponse(notice)
        );
    }

    @GetMapping("/{noticeId}/comments")
    @Operation(summary = "공지사항 댓글 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = NoticeCommentsResponse.class)))
    public ResponseEntity<ResultResponse<NoticeCommentsResponse>> getNoticeComment(
            @PathVariable long noticeId
    ) {
        List<NoticeComment> noticeComments = noticeQueryService.getNoticeComment(noticeId);
        List<NoticeCommentSummaryResponse> items = noticeMapper.toCommentItemResponse(noticeComments);

        return ResponseFactory.ok(
                NoticeCommentsResponse.builder()
                        .items(items)
                        .build()
        );
    }

    @PostMapping("/{noticeId}/comments")
    @Operation(summary = "공지사항 댓글 등록")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> createNoticeComment(
            @PathVariable long noticeId,
            @Valid @RequestBody NoticeCommentCreateRequest request
    ) {
        noticeCommandService.createNoticeComment(noticeId, request);

        return ResponseFactory.ok();
    }

    @PutMapping("/{noticeId}/comments/{noticeCommentId}")
    @Operation(summary = "공지사항 댓글 수정")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> updateNoticeComment(
            @PathVariable long noticeId,
            @PathVariable long noticeCommentId,
            @Valid @RequestBody NoticeCommentUpdateRequest request,
            @AuthenticationPrincipal MemberPrincipal memberPrincipal
    ) {
        noticeCommandService.updateNoticeComment(noticeId, noticeCommentId, request, memberPrincipal.getMemberId());

        return ResponseFactory.ok();
    }

    @DeleteMapping("/{noticeId}/comments/{noticeCommentId}")
    @Operation(summary = "공지사항 댓글 삭제")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> deleteNoticeComment(
            @PathVariable long noticeId,
            @PathVariable long noticeCommentId,
            @AuthenticationPrincipal MemberPrincipal memberPrincipal
    ) {
        noticeCommandService.deleteNoticeComment(noticeId, noticeCommentId, memberPrincipal.getMemberId());

        return ResponseFactory.ok();
    }
}
