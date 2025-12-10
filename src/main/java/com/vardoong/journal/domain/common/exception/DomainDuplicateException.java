package com.vardoong.journal.domain.common.exception;

public class DomainDuplicateException extends DomainException {

    public DomainDuplicateException(String targetName) {
        super(targetName + "이(가) 이미 존재합니다.");
    }
}