package com.vardoong.journal.domain.member.domain.exception;

import com.vardoong.journal.domain.common.exception.DomainNotFoundException;

@SuppressWarnings("java:S110") // 예외 클래스에 대한 S110 룰 무시
public class MemberNotFoundException extends DomainNotFoundException {
    public MemberNotFoundException(Long id) {
        super("memberId=" + id);
    }
}