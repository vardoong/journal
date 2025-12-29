package com.vardoong.journal.global.vo;

import java.time.Instant;

public record InstantRange(
        Instant from,
        Instant to
) {

    public InstantRange {
        if (from != null && to != null && from.isAfter(to)) {
            throw new IllegalArgumentException("from 은 to 보다 이후일 수 없습니다.");
        }
    }

    public static InstantRange of(Instant from, Instant to) {
        if (from == null && to == null) {
            return null;
        }
        return new InstantRange(from, to);
    }

    public boolean hasFrom() {
        return from != null;
    }

    public boolean hasTo() {
        return to != null;
    }

    public boolean contains(Instant value) {
        if (value == null) return false;
        if (from != null && value.isBefore(from)) return false;
        if (to != null && value.isAfter(to)) return false; // NOSONAR
        return true;
    }
}