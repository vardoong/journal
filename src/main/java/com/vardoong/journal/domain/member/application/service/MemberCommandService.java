package com.vardoong.journal.domain.member.application.service;

import com.vardoong.journal.domain.member.api.dto.request.MemberUpdateRequest;
import com.vardoong.journal.domain.member.domain.model.Member;
import com.vardoong.journal.domain.member.domain.model.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberCommandService {

    private final MemberRepository memberRepository;

    public void updateMember(Long memberId, MemberUpdateRequest request) {
        Member member = memberRepository.findOrThrow(memberId);

        member.update(
                request.name(),
                request.roadNameAddr(),
                request.dtlAddr(),
                request.postcode()
        );
    }
}
