package com.vardoong.journal.global.vo;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public record LocalDateRange(
        LocalDate from,
        LocalDate to
) {
    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    public LocalDateRange {
        if (from != null && to != null && from.isAfter(to)) {
            throw new IllegalArgumentException("from 은 to 보다 이후일 수 없습니다.");
        }
    }

    public static LocalDateRange of(LocalDate from, LocalDate to) {
        if (from == null && to == null) {
            return null;
        }
        return new LocalDateRange(from, to);
    }

    public InstantRange toInstantRangeKst() {
        if (from == null && to == null) {
            return null;
        }

        Instant fromInstant = null;
        if (from != null) {
            fromInstant = from.atStartOfDay(KST).toInstant();
        }

        Instant toInstant = null;
        if (to != null) {
            toInstant = to
                    .plusDays(1)
                    .atStartOfDay(KST)
                    .toInstant()
                    .minusNanos(1);
        }

        return InstantRange.of(fromInstant, toInstant);
    }
}