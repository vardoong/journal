package com.vardoong.journal.domain.common.exception;

public class DomainNotFoundException extends DomainException {

    public DomainNotFoundException(String targetName) {
        super(targetName + "을(를) 찾을 수 없습니다.");
    }
}