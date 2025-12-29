package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.repository.NoticeCommentRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoticeCommentJpaRepository
        extends JpaRepository<NoticeComment, Long>, NoticeCommentRepository {
}
