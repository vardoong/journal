package com.vardoong.journal.domain.notice.domain.repository.dto;

import com.vardoong.journal.domain.notice.api.dto.request.NoticesAdminRequest;
import com.vardoong.journal.global.vo.InstantRange;
import com.vardoong.journal.global.vo.LocalDateRange;

public record NoticeAdminSearchCondition(
        String q,
        Boolean pinned,
        Boolean deleted,
        InstantRange exposureStartRange,
        InstantRange exposureEndRange
) {
    public static NoticeAdminSearchCondition from(NoticesAdminRequest r) {
        LocalDateRange exposureStart = LocalDateRange.of(
                r.exposureStartFrom(),
                r.exposureStartTo()
        );
        LocalDateRange exposureEnd = LocalDateRange.of(
                r.exposureEndFrom(),
                r.exposureEndTo()
        );

        InstantRange exposureStartRange = exposureStart != null ? exposureStart.toInstantRangeKst() : null;
        InstantRange exposureEndRange = exposureEnd != null ? exposureEnd.toInstantRangeKst() : null;

        return new NoticeAdminSearchCondition(
                r.q(),
                r.pinned(),
                r.deleted(),
                exposureStartRange,
                exposureEndRange
        );
    }
}