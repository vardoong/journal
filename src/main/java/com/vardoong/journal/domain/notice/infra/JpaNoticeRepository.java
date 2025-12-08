package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaNoticeRepository extends JpaRepository<Notice, Long>, NoticeRepository {
}
