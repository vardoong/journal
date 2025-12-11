package com.vardoong.journal.domain.notice.application.service;

import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.common.exception.DomainStateException;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.repository.NoticeCommentRepository;
import com.vardoong.journal.domain.notice.domain.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NoticeQueryService {

    private final NoticeRepository noticeRepository;
    private final NoticeCommentRepository noticeCommentRepository;

    public List<Notice> getNotices(boolean isAdmin) {
        if (isAdmin) {
            return noticeRepository.findAll();
        } else {
            return noticeRepository.findVisible();
        }
    }

    @Transactional
    public Notice getNotice(long noticeId, boolean isAdmin) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        if (notice.isDeleted()) {
            throw new DomainStateException("삭제된 공지사항입니다.");
        }

        if (!notice.getExposurePeriod().isActiveAt(Instant.now())) {
            throw new DomainStateException("비공개 처리된 공지사항입니다.");
        }

        if (!isAdmin) {
            notice.increaseViewCount();
        }

        return notice;
    }

    public List<NoticeComment> getNoticeComment(Long noticeId) {
        return noticeCommentRepository.findByNoticeIdAndDeleted(noticeId, false);
    }
}
