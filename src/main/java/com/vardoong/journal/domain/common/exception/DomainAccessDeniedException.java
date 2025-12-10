package com.vardoong.journal.domain.common.exception;

public class DomainAccessDeniedException extends DomainException {

    public DomainAccessDeniedException(String targetName) {
        super(targetName + " 권한이 없습니다.");
    }
}