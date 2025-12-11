package com.vardoong.journal.domain.notice.domain.vo;

import com.vardoong.journal.domain.common.exception.DomainValidationException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class NoticeTitle {

    @Size(min = 3, max = 100)
    @NotNull
    @Column(name = "title", nullable = false, length = 100)
    private String value;

    public NoticeTitle(String value) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException("제목은 공백일 수 없습니다.");
        }
        if (value.length() < 3 || value.length() > 100) {
            throw new DomainValidationException("제목은 3자 이상 100자 이하여야 합니다.");
        }
        this.value = value;
    }

    // 값 객체니까 equals / hashCode 는 value 기준으로
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NoticeTitle that)) return false;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}