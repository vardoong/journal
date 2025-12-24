package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class NoticeRepositoryImpl implements NoticeRepository {

    private final JpaNoticeRepository jpa;

    @Override
    public Page<Notice> findAll(Pageable pageable) {
        return jpa.findAll(pageable);
    }

    @Override
    public Page<Notice> findAllByTitle(Pageable pageable, String title) {
        return jpa.findAllByTitle_ValueContaining(pageable, title);
    }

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

}
