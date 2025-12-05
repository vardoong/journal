package com.vardoong.journal.global.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@Schema(description = "공통 응답")
public class ResultResponse<T> {

    @Schema(description = "응답 코드", example = "COMMON-9000")
    private String code;

    @Schema(description = "응답 메세지", example = "요청이 성공했습니다.")
    private String message;

    @Schema(description = "응답 데이터")
    private T data;

    public static <T> ResultResponse<T> success(T data) {
        ResponseCode responseCode = ResponseCode.OK;
        return ResultResponse.<T>builder()
                .code(responseCode.getFullCode())
                .message(responseCode.getMessage())
                .data(data)
                .build();
    }

    public static <T> ResultResponse<T> success(String message, T data) {
        ResponseCode responseCode = ResponseCode.OK;
        return ResultResponse.<T>builder()
                .code(responseCode.getFullCode())
                .message(message)
                .data(data)
                .build();
    }
}