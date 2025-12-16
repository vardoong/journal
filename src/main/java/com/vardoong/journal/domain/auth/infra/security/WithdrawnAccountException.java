package com.vardoong.journal.domain.auth.infra.security;

import com.vardoong.journal.global.response.ResponseCode;
import org.springframework.security.core.AuthenticationException;

/**
 * 탈퇴한 사용자 로그인 시도 시 발생하는 인증 예외
 */
public class WithdrawnAccountException extends AuthenticationException {

    public WithdrawnAccountException() {
        super(ResponseCode.USER_WITHDRAWN.getMessage());
    }
}