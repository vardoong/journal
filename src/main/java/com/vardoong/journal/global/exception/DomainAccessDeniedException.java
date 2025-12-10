package com.vardoong.journal.global.exception;

public class DomainAccessDeniedException extends DomainException {

    public DomainAccessDeniedException(String targetName) {
        super(targetName + " 권한이 없습니다.");
    }
}