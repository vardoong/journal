package com.vardoong.journal.domain.notice.application.service;

import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NoticeQueryService {

    private final NoticeRepository noticeRepository;

    public List<Notice> getNotices() {return noticeRepository.findAll();}
}
