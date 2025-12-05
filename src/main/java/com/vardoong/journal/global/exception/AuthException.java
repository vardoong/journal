package com.vardoong.journal.global.exception;

import com.vardoong.journal.global.response.ResponseCode;

public class AuthException extends CommonException {

    public AuthException(ResponseCode responseCode) {
        super(responseCode);
    }
}
