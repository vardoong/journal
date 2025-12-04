package com.vardoong.journal.global.exception;

import com.vardoong.journal.global.response.ResponseCode;
import lombok.Getter;

@Getter
public class CommonException extends RuntimeException {

    private final ResponseCode responseCode;

    public CommonException(ResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode;
    }
}
