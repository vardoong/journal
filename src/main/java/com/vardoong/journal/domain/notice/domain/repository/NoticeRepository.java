package com.vardoong.journal.domain.notice.domain.repository;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.repository.dto.NoticeAdminSearchCondition;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface NoticeRepository {

    Page<Notice> search(Pageable pageable, NoticeAdminSearchCondition condition);

    Page<Notice> findVisible(Pageable pageable);

    Optional<Notice> findById(Long id);

    Notice save(Notice notice);
}
