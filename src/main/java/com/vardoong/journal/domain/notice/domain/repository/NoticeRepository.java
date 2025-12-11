package com.vardoong.journal.domain.notice.domain.repository;

import com.vardoong.journal.domain.notice.domain.model.Notice;

import java.util.List;
import java.util.Optional;

public interface NoticeRepository {

    List<Notice> findAll();

    List<Notice> findVisible();

    Optional<Notice> findById(Long id);

    Notice save(Notice notice);
}
