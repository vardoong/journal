package com.vardoong.journal.global.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public class ErrorResponse {

    @Schema(description = "응답 상태 코드", implementation = ResponseCode.class)
    private final String code;

    @Schema(description = "http status 값")
    private final int status;

    @Schema(description = "에러 메시지")
    private final String message;

    @Schema(description = "에러 발생 시각")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    private final Instant timestamp;

    @Schema(description = "필드 에러 목록", nullable = true)
    private final List<FieldErrorDetail> errorFields;

    private ErrorResponse(String code, String message, List<FieldErrorDetail> errorFields, int status) {
        this.code = code;
        this.status = status;
        this.message = message;
        this.errorFields = errorFields;
        this.timestamp = Instant.now();
    }

    public static ErrorResponse of(ResponseCode responseCode) {
        return new ErrorResponse(
                responseCode.name(),
                responseCode.getMessage(),
                null,
                responseCode.getHttpStatus().value()
        );
    }

    public static ErrorResponse of(ResponseCode responseCode, List<FieldErrorDetail> errors) {
        return new ErrorResponse(
                responseCode.name(),
                responseCode.getMessage(),
                errors,
                responseCode.getHttpStatus().value()
        );
    }

    public static ErrorResponse of(ResponseCode responseCode, String customMessage) {
        return new ErrorResponse(
                responseCode.name(),
                customMessage,
                null,
                responseCode.getHttpStatus().value()
        );
    }

    @Schema(description = "필드 에러 세부사항")
    public record FieldErrorDetail(
            @Schema(description = "에러가 발생한 필드명") String field,
            @Schema(description = "에러 사유") String reason
    ) {}
}
