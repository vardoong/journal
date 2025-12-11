package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.api.dto.response.NoticeCommentItemResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeListItemAdminResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeListItemResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeResponse;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.vo.NoticeTitle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NoticeMapper {

    NoticeListItemResponse toListItemResponse(Notice notice);

    List<NoticeListItemResponse> toListItemResponse(List<Notice> notices);

    @Mapping(source = "exposurePeriod.start", target = "exposureStartAt")
    @Mapping(source = "exposurePeriod.end", target = "exposureEndAt")
    NoticeListItemAdminResponse toListItemAdminResponse(Notice notice);

    List<NoticeListItemAdminResponse> toListItemAdminResponse(List<Notice> notices);

    NoticeResponse toNoticeResponse(Notice notice);

    @Mapping(source = "id", target = "noticeCommentId")
    NoticeCommentItemResponse toCommentItemResponse(NoticeComment noticeComment);

    List<NoticeCommentItemResponse> toCommentItemResponse(List<NoticeComment> noticeComments);

    // NoticeTitle → String
    default String map(NoticeTitle title) {
        return title == null ? null : title.getValue();
    }
}