package com.vardoong.journal.domain.notice.application.service;

import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.common.exception.DomainValidationException;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCommentCreateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCommentUpdateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCreateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeUpdateRequest;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.repository.NoticeCommentRepository;
import com.vardoong.journal.domain.notice.domain.repository.NoticeRepository;
import com.vardoong.journal.domain.notice.domain.vo.ExposurePeriod;
import com.vardoong.journal.domain.notice.domain.vo.NoticeTitle;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NoticeCommandService {

    private final NoticeRepository noticeRepository;
    private final NoticeCommentRepository noticeCommentRepository;

    public void createNotice(NoticeCreateRequest request) {
        Notice notice = Notice.builder()
                .title(new NoticeTitle(request.title()))
                .content(request.content())
                .pinned(request.pinned())
                .exposurePeriod(new ExposurePeriod(request.exposureStartAt(), request.exposureEndAt()))
                .build();

        noticeRepository.save(notice);
    }

    public void updateNotice(Long noticeId, NoticeUpdateRequest request) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        notice.update(
                request.title(),
                request.content(),
                request.pinned(),
                request.exposureStartAt(),
                request.exposureEndAt()
        );
    }

    public void deleteNotice(Long noticeId) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        notice.delete();
    }

    public void restoreNotice(Long noticeId) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        notice.restore();
    }

    public void createNoticeComment(Long noticeId, NoticeCommentCreateRequest request) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        NoticeComment parent = null;
        if (request.parentNoticeCommentId() != null) {
            parent = noticeCommentRepository.findById(request.parentNoticeCommentId())
                    .orElseThrow(() -> new DomainNotFoundException("상위 댓글"));

            if (!parent.getNotice().getId().equals(notice.getId())) {
                throw new DomainValidationException("공지사항 id 값이 다릅니다.");
            }
        }

        NoticeComment noticeComment = NoticeComment.builder()
                .notice(notice)
                .parent(parent)
                .content(request.content())
                .build();
        notice.addNoticeComment(noticeComment);
    }

    public void updateNoticeComment(
            Long noticeId,
            Long noticeCommentId,
            NoticeCommentUpdateRequest request,
            Long loginMemberId
    ) {
        noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        NoticeComment noticeComment = noticeCommentRepository.findById(noticeCommentId)
                .orElseThrow(() -> new DomainNotFoundException("댓글"));

        if (!noticeComment.getCreatedBy().equals(loginMemberId)) {
            throw new DomainValidationException("본인 댓글만 수정할 수 있습니다.");
        }

        noticeComment.update(
                request.content()
        );
    }

    public void deleteNoticeComment(Long noticeId, Long noticeCommentId, Long loginMemberId) {
        noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        NoticeComment noticeComment = noticeCommentRepository.findById(noticeCommentId)
                .orElseThrow(() -> new DomainNotFoundException("댓글"));

        if (!noticeComment.getCreatedBy().equals(loginMemberId)) {
            throw new DomainValidationException("본인 댓글만 삭제할 수 있습니다.");
        }

        noticeComment.delete();
    }
}
