package com.vardoong.journal.domain.member.api.controller;

import com.vardoong.journal.domain.member.api.dto.request.MemberUpdateRequest;
import com.vardoong.journal.domain.member.api.dto.response.MemberDetailResponse;
import com.vardoong.journal.domain.member.application.service.MemberCommandService;
import com.vardoong.journal.domain.member.application.service.MemberQueryService;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.infra.MemberMapper;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
import com.vardoong.journal.global.dto.MemberPrincipal;
import com.vardoong.journal.global.response.ResponseFactory;
import com.vardoong.journal.global.response.ResultResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/members")
@Tag(name = "[일반] 회원")
public class MemberController {

    private final MemberQueryService memberQueryService;
    private final MemberCommandService memberCommandService;
    private final MemberMapper memberMapper;

    @PutMapping
    @Operation(summary = "내 정보 수정", description = "로그인 유저의 회원 정보 수정")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> updateMember(
            @AuthenticationPrincipal MemberPrincipal memberPrincipal,
            @Valid @RequestBody MemberUpdateRequest request
    ) {
        memberCommandService.updateMember(memberPrincipal.getMemberId(), request);
        return ResponseFactory.ok();
    }


    @GetMapping("/me")
    @Operation(summary = "내 정보 상세 조회", description = "내 정보 조회")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "성공",
            content = @Content(schema = @Schema(implementation = MemberDetailResponse.class)))
    public ResponseEntity<ResultResponse<MemberDetailResponse>> getMe(
            @AuthenticationPrincipal MemberPrincipal memberPrincipal
    ) {
        Member member = memberQueryService.getMember(memberPrincipal.getMemberId());
        return ResponseFactory.ok(
                memberMapper.toDetailResponse(member)
        );
    }
}
