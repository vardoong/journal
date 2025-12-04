package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

import java.time.Instant;

@Getter
@Schema(description = "공통 응답")
public class ResultResponse<T> {

    @Schema(description = "응답 코드", implementation = ResponseCode.class)
    private final String code;      // "SUCCESS", "CREATED" 등
    private final int status;       // 200, 201 ...
    private final String message;   // "요청이 성공했습니다."
    private final T data;           // 실제 응답 데이터
    private final Instant timestamp;

    private ResultResponse(String code, int status, String message, T data) {
        this.code = code;
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = Instant.now();
    }

    public static <T> ResultResponse<T> success(T data) {
        ResponseCode responseCode = ResponseCode.OK;
        return new ResultResponse<>(
                responseCode.getHttpStatus().getReasonPhrase(),
                responseCode.getHttpStatus().value(),
                responseCode.getMessage(),
                data);
    }

    public static <T> ResultResponse<T> success(String message, T data) {
        ResponseCode responseCode = ResponseCode.OK;
        return new ResultResponse<>(
                responseCode.getHttpStatus().getReasonPhrase(),
                responseCode.getHttpStatus().value(),
                message,
                data);
    }
}