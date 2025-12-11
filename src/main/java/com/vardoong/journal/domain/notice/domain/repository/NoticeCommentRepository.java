package com.vardoong.journal.domain.notice.domain.repository;

import com.vardoong.journal.domain.notice.domain.model.NoticeComment;

import java.util.List;
import java.util.Optional;

public interface NoticeCommentRepository {

    Optional<NoticeComment> findById(long id);

    List<NoticeComment> findByNoticeIdAndDeleted(long noticeId, boolean deleted);
}
