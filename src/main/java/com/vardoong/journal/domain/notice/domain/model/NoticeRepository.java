package com.vardoong.journal.domain.notice.domain.model;

import java.util.List;
import java.util.Optional;

public interface NoticeRepository {

    List<Notice> findAll();

    List<Notice> findByIsDeleted(boolean isDeleted);

    Optional<Notice> findById(Long id);

    Notice save(Notice notice);
}
