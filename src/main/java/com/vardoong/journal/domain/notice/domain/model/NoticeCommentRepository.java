package com.vardoong.journal.domain.notice.domain.model;

import java.util.List;
import java.util.Optional;

public interface NoticeCommentRepository {

    Optional<NoticeComment> findById(long id);

    List<NoticeComment> findByNoticeIdAndIsDeleted(long noticeId, boolean isDeleted);
}
