package com.vardoong.journal.domain.member.infra;

import com.vardoong.journal.domain.member.api.dto.response.MemberDetailResponse;
import com.vardoong.journal.domain.member.api.dto.response.MemberSummaryResponse;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.domain.member.domain.vo.MobileNo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    @Mapping(target = "roadNameAddr", source = "address.roadNameAddr")
    @Mapping(target = "dtlAddr", source = "address.dtlAddr")
    @Mapping(target = "postcode", source = "address.postcode")
    MemberDetailResponse toDetailResponse(Member member);

    List<MemberSummaryResponse> toListItemResponses(List<Member> members);

    // --- VO → String 매핑 헬퍼 메서드들 ---

    default String map(Email email) {
        return email == null ? null : email.getValue();
    }

    default String map(MobileNo mobileNo) {
        return mobileNo == null ? null : mobileNo.getValue();
    }
}
