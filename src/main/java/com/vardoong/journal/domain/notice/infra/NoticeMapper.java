package com.vardoong.journal.domain.notice.infra;

import com.vardoong.journal.domain.notice.api.dto.response.NoticeCommentSummaryResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeDetailResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeSummaryAdminResponse;
import com.vardoong.journal.domain.notice.api.dto.response.NoticeSummaryResponse;
import com.vardoong.journal.domain.notice.domain.model.Notice;
import com.vardoong.journal.domain.notice.domain.model.NoticeComment;
import com.vardoong.journal.domain.notice.domain.vo.NoticeTitle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NoticeMapper {

    NoticeSummaryResponse toListItemResponse(Notice notice);

    List<NoticeSummaryResponse> toListItemResponse(List<Notice> notices);

    @Mapping(source = "exposurePeriod.start", target = "exposureStartAt")
    @Mapping(source = "exposurePeriod.end", target = "exposureEndAt")
    NoticeSummaryAdminResponse toListItemAdminResponse(Notice notice);

    List<NoticeSummaryAdminResponse> toListItemAdminResponse(List<Notice> notices);

    @Mapping(source = "exposurePeriod.start", target = "exposureStartAt")
    @Mapping(source = "exposurePeriod.end", target = "exposureEndAt")
    NoticeDetailResponse toNoticeResponse(Notice notice);

    @Mapping(source = "id", target = "noticeCommentId")
    NoticeCommentSummaryResponse toCommentItemResponse(NoticeComment noticeComment);

    List<NoticeCommentSummaryResponse> toCommentItemResponse(List<NoticeComment> noticeComments);

    // NoticeTitle → String
    default String map(NoticeTitle title) {
        return title == null ? null : title.getValue();
    }
}