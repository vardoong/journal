package com.vardoong.journal.domain.notice.infra;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.PathBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.QNotice;
import com.vardoong.journal.domain.notice.domain.repository.NoticeRepository;
import com.vardoong.journal.domain.notice.domain.repository.dto.NoticeAdminSearchCondition;
import com.vardoong.journal.global.utils.QuerydslSortUtils;
import com.vardoong.journal.global.vo.InstantRange;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class NoticeRepositoryImpl implements NoticeRepository {

    private final NoticeJpaRepository jpa;
    private final JPAQueryFactory queryFactory;

    @Override
    public Page<Notice> findVisible(Pageable pageable) {
        Instant now = Instant.now();
        return jpa.findVisible(now, pageable);
    }

    @Override
    public Optional<Notice> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public Notice save(Notice notice) {
        return jpa.save(notice);
    }

    @Override
    public Page<Notice> search(Pageable pageable, NoticeAdminSearchCondition condition) {
        QNotice notice = QNotice.notice;

        BooleanBuilder builder = new BooleanBuilder();

        if (condition.q() != null && !condition.q().isBlank()) {
            builder.and(notice.title.value.containsIgnoreCase(condition.q()));
        }

        if (condition.pinned() != null) {
            builder.and(notice.pinned.eq(condition.pinned()));
        }

        if (condition.deleted() != null) {
            builder.and(notice.deleted.eq(condition.deleted()));
        }

        InstantRange startRange = condition.exposureStartRange();
        if (startRange != null) {
            if (startRange.hasFrom()) {
                builder.and(notice.exposurePeriod.start.goe(startRange.from()));
            }
            if (startRange.hasTo()) {
                builder.and(notice.exposurePeriod.start.loe(startRange.to()));
            }
        }

        InstantRange endRange = condition.exposureEndRange();
        if (endRange != null) {
            if (endRange.hasFrom()) {
                builder.and(notice.exposurePeriod.end.goe(endRange.from()));
            }
            if (endRange.hasTo()) {
                builder.and(notice.exposurePeriod.end.loe(endRange.to()));
            }
        }

        PathBuilder<Notice> path = new PathBuilder<>(Notice.class, "notice");

        // 본문 쿼리
        List<Notice> content = queryFactory
                .selectFrom(notice)
                .where(builder)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(QuerydslSortUtils.toOrderSpecifiers(pageable.getSort(), path))
                .fetch();

        // count 쿼리
        long total = Optional.ofNullable(
                queryFactory
                        .select(notice.count())
                        .from(notice)
                        .where(builder)
                        .fetchOne()
        ).orElse(0L);

        return new PageImpl<>(content, pageable, total);
    }
}
