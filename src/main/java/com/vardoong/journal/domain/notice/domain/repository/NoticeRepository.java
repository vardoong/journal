package com.vardoong.journal.domain.notice.domain.repository;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NoticeRepository {

    Page<Notice> findAll(Pageable pageable);

    Page<Notice> findAllByTitle(Pageable pageable, String title);

    Page<Notice> findVisible(Pageable pageable);

    Optional<Notice> findById(Long id);

    Notice save(Notice notice);
}
