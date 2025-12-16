package com.vardoong.journal.domain.auth.api.controller;

import com.vardoong.journal.domain.auth.api.dto.request.LoginRequest;
import com.vardoong.journal.domain.auth.api.dto.request.RefreshTokenRequest;
import com.vardoong.journal.domain.auth.api.dto.request.SignupRequest;
import com.vardoong.journal.domain.auth.api.dto.response.TokenResponse;
import com.vardoong.journal.domain.auth.application.service.AuthService;
import com.vardoong.journal.global.annotation.CommonErrorResponses;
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
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
@Tag(name = "[일반] 인증")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    @Operation(summary = "회원가입", description = "회원가입 후 토큰을 반환합니다.")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "회원가입 성공",
            content = @Content(schema = @Schema(implementation = TokenResponse.class)))
    public ResponseEntity<ResultResponse<TokenResponse>> signup(@Valid @RequestBody SignupRequest request) {
        return ResponseFactory.ok(authService.signup(request));
    }

    @PostMapping("/login")
    @Operation(summary = "로그인", description = "로그인 성공시 토큰을 반환합니다.")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "로그인 성공",
            content = @Content(schema = @Schema(implementation = TokenResponse.class)))
    public ResponseEntity<ResultResponse<TokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseFactory.ok(authService.login(request));
    }

    @PostMapping("/token/refresh")
    @Operation(summary = "토큰 리프레시", description = "리프레시 토큰을 확인하여 인증 토큰 갱신")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "토큰 리프레시 성공",
            content = @Content(schema = @Schema(implementation = TokenResponse.class)))
    public ResponseEntity<ResultResponse<TokenResponse>> refresh(
            @RequestBody RefreshTokenRequest request
    ) {
        TokenResponse response = authService.refresh(request.refreshToken());
        return ResponseFactory.ok(response);
    }

    @PostMapping("/logout")
    @Operation(summary = "로그아웃", description = "레디스에서 토큰 정보 삭제")
    @CommonErrorResponses
    @ApiResponse(responseCode = "200", description = "로그아웃 성공",
            content = @Content(schema = @Schema(implementation = ResultResponse.class)))
    public ResponseEntity<ResultResponse<Void>> logout(
            @AuthenticationPrincipal MemberPrincipal principal
    ) {
        authService.logout(principal.memberId());
        return ResponseFactory.ok();
    }
}