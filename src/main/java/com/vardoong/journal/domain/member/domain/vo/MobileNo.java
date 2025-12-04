package com.vardoong.journal.domain.member.domain.vo;

import jakarta.persistence.Embeddable;

@Embeddable
public record MobileNo(String value) {

    public MobileNo {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("휴대폰 번호는 필수입니다.");
        }
        if (!value.matches("^01\\d{8,9}$")) {
            throw new IllegalArgumentException("휴대폰 번호 형식이 올바르지 않습니다.");
        }
    }

    @Override
    public String toString() {
        return value;
    }
}