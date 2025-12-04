package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
@Schema(description = "응답용 코드", enumAsRef = true)
public enum ResponseCode {

    // 공통 성공
    @Schema(description = "요청 성공")
    OK(HttpStatus.OK, "요청 성공"),

    // 인증 관련
    @Schema(description = "이미 가입된 이메일입니다.")
    EMAIL_DUPLICATE(HttpStatus.BAD_REQUEST, "이미 가입된 이메일입니다."),

    @Schema(description = "이미 가입된 번호입니다.")
    MOBILE_DUPLICATE(HttpStatus.BAD_REQUEST, "이미 가입된 번호입니다."),

    // 에러 관련
    @Schema(description = "존재하지 않는 사용자입니다.")
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 사용자입니다."),

    @Schema(description = "비밀번호가 일치하지 않습니다.")
    PASSWORD_MISMATCH(HttpStatus.BAD_REQUEST, "비밀번호가 일치하지 않습니다."),

    @Schema(description = "유효하지 않은 토큰입니다.")
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "유효하지 않은 토큰입니다."),

    @Schema(description = "권한이 없습니다.")
    UNAUTHORIZED_ACCESS(HttpStatus.FORBIDDEN, "권한이 없습니다."),

    @Schema(description = "요청 Body가 비어있거나 잘못되었습니다.")
    WRONG_REQUEST_BODY(HttpStatus.BAD_REQUEST, "요청 Body가 비어있거나 잘못되었습니다."),

    @Schema(description = "요청 검증에 실패했습니다.")
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "요청 검증에 실패했습니다."),

    @Schema(description = "서버 오류가 발생했습니다.")
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),

    // 권한 에러
    @Schema(description = "인증이 필요합니다.")
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),

    @Schema(description = "접근 권한이 없습니다.")
    FORBIDDEN(HttpStatus.FORBIDDEN, "접근 권한이 없습니다.");

    private final HttpStatus httpStatus;
    private final String message;
}
