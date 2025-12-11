package com.vardoong.journal.domain.notice.domain.vo;

import com.vardoong.journal.domain.common.exception.DomainValidationException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ExposurePeriod {

    @NotNull
    @Column(name = "exposure_start_at", nullable = false)
    private Instant start;

    @Column(name = "exposure_end_at")
    private Instant end;

    public ExposurePeriod(Instant start, Instant end) {
        if (start == null) {
            throw new DomainValidationException("노출 시작일시는 필수입니다.");
        }
        if (end != null && start.isAfter(end)) {
            throw new DomainValidationException("노출 시작일시는 노출 종료일시보다 이후일 수 없습니다.");
        }
        this.start = start;
        this.end = end;
    }

    /**
     * 부분 변경용 – null 들어온 값은 기존 값 유지
     */
    public ExposurePeriod change(Instant newStart, Instant newEnd) {
        Instant finalStart = newStart != null ? newStart : this.start;
        Instant finalEnd = newEnd != null ? newEnd : this.end;
        return new ExposurePeriod(finalStart, finalEnd); // 여기서 다시 검증
    }

    public boolean isActiveAt(Instant now) {
        if (now == null) return false;
        if (end == null) {
            return !now.isBefore(start); // 시작 이후 계속
        }
        return !now.isBefore(start) && !now.isAfter(end);
    }
}