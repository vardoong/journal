package com.vardoong.journal.domain.auth.infra.jwt;

import com.vardoong.journal.global.response.ResponseCode;
import lombok.Getter;
import org.springframework.security.core.AuthenticationException;

@Getter
public class JwtAuthException extends AuthenticationException {
    private final ResponseCode responseCode;

    public JwtAuthException(ResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode;
    }

}