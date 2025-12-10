package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.ConstraintViolation;
import lombok.Builder;
import lombok.Getter;
import org.springframework.validation.BindingResult;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.List;

@Getter
@Builder
@Schema(description = "에러 응답 형태")
public class ErrorResponse {

    @Schema(description = "응답 코드", example = "AUTH-1003")
    private String code;

    @Schema(description = "에러 메시지", example = "존재하지 않는 사용자입니다.")
    private String message;

    @Schema(description = "필드 검증 에러 목록", nullable = true)
    private List<FieldError> fieldErrors;

    // 공통
    public static ErrorResponse of(ResponseCode responseCode) {
        return ErrorResponse.builder()
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .build();
    }

    // 공통 + 추가 메세지 포함
    public static ErrorResponse of(ResponseCode responseCode, String detailMessage) {
        return ErrorResponse.builder()
                .code(responseCode.getCode())
                .message(detailMessage)
                .build();
    }

    // @Valid 실패 (BindingResult)
    public static ErrorResponse of(ResponseCode responseCode, BindingResult bindingResult) {
        return ErrorResponse.builder()
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .fieldErrors(FieldError.of(bindingResult))
                .build();
    }

    // @Valid 실패 (ConstraintViolation)
    public static ErrorResponse of(ResponseCode responseCode, java.util.Set<ConstraintViolation<?>> violations) {
        return ErrorResponse.builder()
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .fieldErrors(FieldError.of(violations))
                .build();
    }

    // JSON 매핑 오류
    public static ErrorResponse of(ResponseCode responseCode, InvalidFormatException invalidFormatEx) {
        return ErrorResponse.builder()
                .code(responseCode.getCode())
                .message(responseCode.getMessage())
                .fieldErrors(FieldError.of(invalidFormatEx))
                .build();
    }

    @Schema(description = "필드 단위 검증 에러")
    @Getter
    @Builder
    public static class FieldError {
        @Schema(description = "필드명", example = "email")
        private final String field;

        @Schema(description = "거부된 값", example = "not-an-email")
        private final String value;

        @Schema(description = "에러 사유", example = "이메일 형식이 아닙니다.")
        private final String reason;

        public static List<FieldError> of(BindingResult bindingResult) {
            return bindingResult.getFieldErrors().stream()
                    .map(error -> FieldError.builder()
                            .field(error.getField())
                            .value(error.getRejectedValue() == null ? "" : error.getRejectedValue().toString())
                            .reason(error.getDefaultMessage())
                            .build())
                    .toList();
        }

        public static List<FieldError> of(java.util.Set<ConstraintViolation<?>> violations) {
            return violations.stream()
                    .map(violation -> FieldError.builder()
                            .field(violation.getPropertyPath().toString())
                            .value(violation.getInvalidValue() == null ? "" : violation.getInvalidValue().toString())
                            .reason(violation.getMessage())
                            .build())
                    .toList();
        }

        public static List<FieldError> of(InvalidFormatException invalidFormatEx) {
            // 어떤 필드에서 에러 났는지 추출
            String fieldName = invalidFormatEx.getPath().isEmpty()
                    ? null
                    : invalidFormatEx.getPath().get(invalidFormatEx.getPath().size() - 1).getPropertyName();

            // fieldErrors 구조에 맞게 변환 (네가 쓰는 타입에 맞춰서 수정)
            return fieldName == null
                    ? List.of()
                    : List.of(
                    FieldError
                            .builder()
                            .field(fieldName)
                            .value(invalidFormatEx.getValue().toString())
                            .reason("유효한 형식이 아닙니다.")
                            .build()
            );
        }
    }
}