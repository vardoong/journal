package com.vardoong.journal.domain.member.application.service;

import com.vardoong.journal.domain.common.api.dto.reqeust.PageRequestDto;
import com.vardoong.journal.domain.member.api.dto.request.MembersAdminRequest;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberQueryService {

    private final MemberRepository memberRepository;

    public Page<Member> getMembers(PageRequestDto pageRequestDto, MembersAdminRequest request) {
        Pageable pageable = pageRequestDto.toPageable(request.toSort());
        String searchText = request.searchText();

        if (searchText == null || searchText.isBlank()) {
            return memberRepository.findAllBy(pageable);
        } else {
            return memberRepository.findAllByEmailOrName(pageable, searchText, searchText);
        }
    }

    public Member getMember(Long memberId) {
        return memberRepository.findOrThrow(memberId);
    }
}