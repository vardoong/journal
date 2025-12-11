package com.vardoong.journal.domain.notice.application.service;

import com.vardoong.journal.domain.common.exception.DomainNotFoundException;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeCreateRequest;
import com.vardoong.journal.domain.notice.api.dto.request.NoticeUpdateRequest;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NoticeCommandService {

    private final NoticeRepository noticeRepository;

    public void createNotice(NoticeCreateRequest request) {
        Notice notice = Notice.builder()
                .title(request.title())
                .content(request.content())
                .isPinned(request.isPinned())
                .exposureStartAt(request.exposureStartAt())
                .exposureEndAt(request.exposureEndAt())
                .build();

        noticeRepository.save(notice);
    }

    public void updateNotice(Long noticeId, NoticeUpdateRequest request) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new DomainNotFoundException("공지사항"));

        notice.update(
                request.title(),
                request.content(),
                request.isPinned(),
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
}
