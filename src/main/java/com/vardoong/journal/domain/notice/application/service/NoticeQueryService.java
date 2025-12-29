package com.vardoong.journal.domain.notice.application.service;

import com.vardoong.journal.domain.common.api.dto.reqeust.PageRequestDto;
import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.common.exception.DomainStateException;
import com.vardoong.journal.domain.notice.api.dto.request.NoticesAdminRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticesRequest;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.repository.NoticeCommentRepository;
import com.vardoong.journal.domain.notice.domain.repository.NoticeRepository;
import com.vardoong.journal.domain.notice.domain.repository.dto.NoticeAdminSearchCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    // [일반] 조회 가능 공지사항 목록
    public Page<Notice> getNotices(PageRequestDto pageRequestDto, NoticesRequest request) {
        Pageable pageable = pageRequestDto.toPageable(request.toSort());
        return noticeRepository.findVisible(pageable);
    }

    // [관리자] 전체 공지사항 목록
    public Page<Notice> getNotices(PageRequestDto pageRequestDto, NoticesAdminRequest request) {
        Pageable pageable = pageRequestDto.toPageable(request.toSort());
        NoticeAdminSearchCondition condition = NoticeAdminSearchCondition.from(request);
        return noticeRepository.search(pageable, condition);
    }

    @Transactional
    public Notice getNotice(long noticeId, boolean isAdmin) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        if (!isAdmin && notice.isDeleted()) {
            throw new DomainStateException("삭제된 공지사항입니다.");
        }

        if (!isAdmin && !notice.getExposurePeriod().isActiveAt(Instant.now())) {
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
