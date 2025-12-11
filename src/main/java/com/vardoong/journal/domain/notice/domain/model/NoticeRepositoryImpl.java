package com.vardoong.journal.domain.notice.domain.model;

import com.vardoong.journal.domain.notice.infra.JpaNoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class NoticeRepositoryImpl implements NoticeRepository {

    private final JpaNoticeRepository jpa;

    @Override
    public List<Notice> findAll() {
        return jpa.findAll();
    }

    @Override
    public List<Notice> findVisible() {
        Instant now = Instant.now();
        return jpa
                .findByExposureStartAtLessThanEqualAndExposureEndAtGreaterThanEqualAndIsDeleted(
                        now,
                        now,
                        false
                );
    }

    @Override
    public Optional<Notice> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public Notice save(Notice notice) {
        return jpa.save(notice);
    }

}
