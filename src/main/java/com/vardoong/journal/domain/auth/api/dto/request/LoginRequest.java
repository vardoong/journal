package com.vardoong.journal.domain.auth.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank
        @Schema(description = "이메일", example = "user1@mail.com")
        String email,

        @NotBlank
        @Schema(description = "비밀번호", example = "1234")
        String password
) {}
