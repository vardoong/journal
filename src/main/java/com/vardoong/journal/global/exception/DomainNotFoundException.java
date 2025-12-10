package com.vardoong.journal.global.exception;

public class DomainNotFoundException extends DomainException {

    public DomainNotFoundException(String targetName) {
        super(targetName + "을(를) 찾을 수 없습니다.");
    }
}