package com.vardoong.journal.domain.notice.domain.model;

import java.util.List;

public interface NoticeRepository {

    List<Notice> findAll();
}
