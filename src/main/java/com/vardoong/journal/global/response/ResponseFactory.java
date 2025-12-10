package com.vardoong.journal.global.response;

import org.springframework.http.ResponseEntity;

public class ResponseFactory {

    private ResponseFactory() {
        // 객체 생성 못 하게 막기
    }

    public static <T> ResponseEntity<ResultResponse<T>> ok() {
        return ResponseEntity.ok(ResultResponse.success(null));
    }

    public static <T> ResponseEntity<ResultResponse<T>> ok(T data) {
        return ResponseEntity.ok(ResultResponse.success(data));
    }

    public static ResponseEntity<ErrorResponse> error(ResponseCode responseCode) {
        return ResponseEntity
                .status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode));
    }

    public static ResponseEntity<ErrorResponse> error(ResponseCode responseCode, String message) {
        return ResponseEntity
                .status(responseCode.getHttpStatus())
                .body(ErrorResponse.of(responseCode, message));
    }
}
