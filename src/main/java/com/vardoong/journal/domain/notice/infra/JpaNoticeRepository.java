package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface JpaNoticeRepository extends JpaRepository<Notice, Long> {
    List<Notice> findByExposureStartAtLessThanEqualAndExposureEndAtGreaterThanEqualAndIsDeleted(
            Instant exposureStart,
            Instant exposureEnd,
            boolean isDeleted
    );
}
