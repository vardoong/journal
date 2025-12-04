package com.vardoong.journal.domain.auth.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotBlank(message = "{signup.email.notBlank}")
        @Size(min = 5, max = 40)
        @Schema(description = "이메일", example = "user1@mail.com")
        String email,

        @NotBlank(message = "{signup.password.notBlank}")
        @Size(min = 8, max = 30)
        @Schema(description = "비밀번호", example = "1234")
        String password,

        @NotBlank(message = "{signup.name.notBlank}")
        @Size(min = 2, max = 50)
        @Schema(description = "이름", example = "홍길동")
        String name,

        @NotBlank
        @Size(min = 2, max = 20)
        @Schema(description = "별명", example = "동번쩍서번쩍")
        String nickname,

        @NotBlank
        @Size(min = 11, max = 30)
        @Schema(description = "폰번호", example = "01012341234")
        String mobileNo,

        @Schema(description = "도로명 주소", example = "서울 중구 세종대로 99")
        @Size(max = 255)
        String roadNameAddr,

        @Schema(description = "상세 주소", example = "덕수궁")
        @Size(max = 255)
        String dtlAddr,

        @Schema(description = "우편번호", example = "04519")
        @Size(max = 5)
        String postcode
) {}
