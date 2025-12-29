package com.vardoong.journal.domain.member.domain.vo;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class MobileNo {

    private String value;

    protected MobileNo() {}

    public MobileNo(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("휴대폰 번호는 필수입니다.");
        }
        if (!value.matches("^01\\d{8,9}$")) {
            throw new IllegalArgumentException("휴대폰 번호 형식이 올바르지 않습니다.");
        }
        this.value = value;
    }

    @Override
    public String toString() {
        return value;
    }
}