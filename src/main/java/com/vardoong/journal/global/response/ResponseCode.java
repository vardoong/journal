package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
@Schema(description = "응답용 코드", enumAsRef = true)
public enum ResponseCode {

    // ==========================
    // COMMON (9000번대)
    // ==========================
    @Schema(description = "요청 성공")
    OK(CodeCategory.COMMON, 9000, HttpStatus.OK, "요청 성공"),

    @Schema(description = "요청 Body가 비어있거나 잘못되었습니다.")
    WRONG_REQUEST_BODY(CodeCategory.COMMON, 9001, HttpStatus.BAD_REQUEST, "요청 Body가 비어있거나 잘못되었습니다."),

    @Schema(description = "요청 검증에 실패했습니다.")
    VALIDATION_FAILED(CodeCategory.COMMON, 9002, HttpStatus.BAD_REQUEST, "요청 검증에 실패했습니다."),

    @Schema(description = "인증이 필요합니다.")
    UNAUTHORIZED(CodeCategory.COMMON, 9003, HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),

    @Schema(description = "접근 권한이 없습니다.")
    FORBIDDEN(CodeCategory.COMMON, 9004, HttpStatus.FORBIDDEN, "접근 권한이 없습니다."),

    @Schema(description = "서버 오류가 발생했습니다.")
    INTERNAL_SERVER_ERROR(CodeCategory.COMMON, 9999, HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),

    // ==========================
    // AUTH (1000번대)
    // ==========================
    @Schema(description = "이미 가입된 이메일입니다.")
    EMAIL_DUPLICATE(CodeCategory.AUTH, 1001, HttpStatus.BAD_REQUEST, "이미 가입된 이메일입니다."),

    @Schema(description = "이미 가입된 번호입니다.")
    MOBILE_DUPLICATE(CodeCategory.AUTH, 1002, HttpStatus.BAD_REQUEST, "이미 가입된 번호입니다."),

    @Schema(description = "존재하지 않는 사용자입니다.")
    USER_NOT_FOUND(CodeCategory.AUTH, 1003, HttpStatus.NOT_FOUND, "존재하지 않는 사용자입니다."),

    @Schema(description = "비밀번호가 일치하지 않습니다.")
    PASSWORD_MISMATCH(CodeCategory.AUTH, 1004, HttpStatus.BAD_REQUEST, "비밀번호가 일치하지 않습니다."),

    @Schema(description = "유효하지 않은 토큰입니다.")
    INVALID_TOKEN(CodeCategory.AUTH, 1005, HttpStatus.UNAUTHORIZED, "유효하지 않은 토큰입니다."),

    @Schema(description = "권한이 없습니다.")
    UNAUTHORIZED_ACCESS(CodeCategory.AUTH, 1006, HttpStatus.FORBIDDEN, "권한이 없습니다.");

    private final CodeCategory category;
    private final int code;
    private final HttpStatus httpStatus;
    private final String message;

    public String getFullCode() {
        return category.name() + "-" + code;
    }

}