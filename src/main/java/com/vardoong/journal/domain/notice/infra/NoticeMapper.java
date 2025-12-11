package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.api.dto.response.NoticeCommentItemResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeListItemAdminResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeListItemResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeResponse;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NoticeMapper {

    List<NoticeListItemResponse> toListItemResponse(List<Notice> notices);

    List<NoticeListItemAdminResponse> toListItemAdminResponse(List<Notice> notices);

    NoticeResponse toNoticeResponse(Notice notice);


    @Mapping(source = "id", target = "noticeCommentId")
    NoticeCommentItemResponse toCommentItemResponse(NoticeComment noticeComment);

    List<NoticeCommentItemResponse> toCommentItemResponse(List<NoticeComment> noticeComments);
}
