package com.vardoong.journal.domain.member.api.controller.admin;

import com.vardoong.journal.domain.common.api.dto.reqeust.PageRequestDto;
import com.vardoong.journal.domain.member.api.dto.request.MemberUpdateRequest;
import com.vardoong.journal.domain.member.api.dto.request.MembersAdminRequest;
import com.vardoong.journal.domain.member.api.dto.response.MemberDetailResponse;
import com.vardoong.journal.domain.member.api.dto.response.MemberSummaryResponse;
import com.vardoong.journal.domain.member.api.dto.response.MembersResponse;
import com.vardoong.journal.domain.member.application.service.MemberCommandService;
import com.vardoong.journal.domain.member.application.service.MemberQueryService;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.infra.MemberMapper;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
import com.vardoong.journal.global.response.PageMeta;
import com.vardoong.journal.global.response.ResponseFactory;
import com.vardoong.journal.global.response.ResultResponse;
import com.vardoong.journal.global.security.MemberPrincipal;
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
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/admin/members")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "[관리자] 회원")
public class MemberAdminController {

    private final MemberQueryService memberQueryService;
    private final MemberCommandService memberCommandService;
    private final MemberMapper memberMapper;

    @GetMapping
    @Operation(summary = "전체 회원 목록 조회", description = "전체 회원 목록 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = MembersResponse.class)))
    public ResponseEntity<ResultResponse<MembersResponse>> getMembers(
            @ParameterObject @Valid PageRequestDto pageRequestDto,
            @ParameterObject @Valid MembersAdminRequest request
    ) {
        Page<Member> members = memberQueryService.getMembers(pageRequestDto, request);
        List<MemberSummaryResponse> items = memberMapper.toListItemResponses(members.getContent());

        return ResponseFactory.ok(
                MembersResponse.builder()
                        .items(items)
                        .pageMeta(PageMeta.from(members))
                        .build());
    }

    @GetMapping("/{memberId}")
    @Operation(summary = "회원 정보 상세 조회", description = "회원 정보 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = MemberDetailResponse.class)))
    public ResponseEntity<ResultResponse<MemberDetailResponse>> getMember(@PathVariable long memberId) {
        Member member = memberQueryService.getMember(memberId);
        return ResponseFactory.ok(
                memberMapper.toDetailResponse(member)
        );
    }

    @PutMapping("/{memberId}")
    @Operation(summary = "회원 정보 수정", description = "요청 id 의 회원 정보를 수정")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> updateMember(
            @PathVariable Long memberId,
            @Valid @RequestBody MemberUpdateRequest request
    ) {
        memberCommandService.updateMember(memberId, request);
        return ResponseFactory.ok();
    }


    @GetMapping("/me")
    @Operation(summary = "내 정보 조회", description = "내 정보 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = MemberDetailResponse.class)))
    public ResponseEntity<ResultResponse<MemberDetailResponse>> getMe(
            @AuthenticationPrincipal MemberPrincipal memberPrincipal
    ) {
        Member member = memberQueryService.getMember(memberPrincipal.memberId());
        return ResponseFactory.ok(
                memberMapper.toDetailResponse(member)
        );
    }
}
