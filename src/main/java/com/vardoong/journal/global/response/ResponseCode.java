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
    @Schema(description = "성공")
    OK("9000", HttpStatus.OK, "성공"),

    @Schema(description = "요청 Body가 비어있거나 잘못되었습니다.")
    WRONG_REQUEST_BODY("9001", HttpStatus.BAD_REQUEST, "요청 Body가 비어있거나 잘못되었습니다."),

    @Schema(description = "요청 검증에 실패했습니다.")
    VALIDATION_FAILED("9002", HttpStatus.BAD_REQUEST, "요청 검증에 실패했습니다."),

    @Schema(description = "인증이 필요합니다.")
    UNAUTHORIZED("9003", HttpStatus.UNAUTHORIZED, "인증이 필요합니다."),

    @Schema(description = "접근 권한이 없습니다.")
    FORBIDDEN("9004", HttpStatus.FORBIDDEN, "접근 권한이 없습니다."),

    @Schema(description = "이미 존재하는 정보입니다.")
    DUPLICATE("9005", HttpStatus.BAD_REQUEST, "이미 존재하는 정보입니다."),

    @Schema(description = "이미 처리된 내용입니다.")
    CONFLICT("9006", HttpStatus.CONFLICT, "이미 처리된 내용입니다."),

    @Schema(description = "존재하지 않는 정보입니다.")
    NOT_FOUND("9007", HttpStatus.NOT_FOUND, "존재하지 않는 정보입니다."),

    @Schema(description = "서버 오류가 발생했습니다.")
    INTERNAL_SERVER_ERROR("9999", HttpStatus.INTERNAL_SERVER_ERROR, "서버 오류가 발생했습니다."),

    // ==========================
    // AUTH (1000번대)
    // ==========================
    @Schema(description = "존재하지 않는 사용자입니다.")
    USER_NOT_FOUND("1001", HttpStatus.NOT_FOUND, "존재하지 않는 사용자입니다."),

    @Schema(description = "비밀번호가 일치하지 않습니다.")
    PASSWORD_MISMATCH("1002", HttpStatus.BAD_REQUEST, "비밀번호가 일치하지 않습니다."),

    @Schema(description = "유효하지 않은 토큰입니다.")
    INVALID_TOKEN("1003", HttpStatus.UNAUTHORIZED, "유효하지 않은 토큰입니다."),

    @Schema(description = "권한이 없습니다.")
    UNAUTHORIZED_ACCESS("1004", HttpStatus.FORBIDDEN, "권한이 없습니다."),

    @Schema(description = "정지된 사용자입니다.")
    USER_SUSPENDED("1005", HttpStatus.FORBIDDEN, "정지된 사용자입니다."),

    @Schema(description = "잠긴 사용자입니다.")
    USER_LOCKED("1006", HttpStatus.FORBIDDEN, "잠긴 사용자입니다."),

    @Schema(description = "탈퇴한 사용자입니다.")
    USER_WITHDRAWN("1007", HttpStatus.FORBIDDEN, "탈퇴한 사용자입니다.");


    private final String code;
    private final HttpStatus httpStatus;
    private final String message;
}